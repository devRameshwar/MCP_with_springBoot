import { AfterViewInit, Component, OnDestroy } from '@angular/core';
import { Router } from '@angular/router';
import { AuthService } from '../../core/services/auth.service';
import { environment } from '../../../environments/environment';

declare const google: any;

@Component({
  selector: 'app-login',
  templateUrl: './login.component.html',
  styleUrls: ['./login.component.css']
})
export class LoginComponent implements AfterViewInit, OnDestroy {
  email = '';
  password = '';
  errorMessage = '';
  showPassword = false;

  private retryTimeoutId?: ReturnType<typeof setTimeout>;
  private destroyed = false;

  constructor(private authService: AuthService, private router: Router) {}

  ngAfterViewInit(): void {
    this.initializeGoogleSignIn();
  }

  ngOnDestroy(): void {
    this.destroyed = true;
    if (this.retryTimeoutId) {
      clearTimeout(this.retryTimeoutId);
    }
  }

  onSubmit(): void {
    this.errorMessage = '';
    this.authService.login({ email: this.email, password: this.password }).subscribe({
      next: (response) => {
        this.authService.setToken(response.token);
        this.redirectAfterLogin();
      },
      error: () => {
        this.errorMessage = 'Login failed. Please check your email and password.';
      }
    });
  }

  private initializeGoogleSignIn(retriesLeft = 20): void {
    if (this.destroyed) {
      return;
    }
    if (typeof google !== 'undefined' && google.accounts) {
      google.accounts.id.initialize({
        client_id: environment.googleClientId,
        callback: (response: any) => this.handleGoogleSignIn(response)
      });
      google.accounts.id.renderButton(
        document.getElementById('google-signin-button'),
        { theme: 'outline', size: 'large', width: 320 }
      );
      return;
    }
    if (retriesLeft > 0) {
      this.retryTimeoutId = setTimeout(() => this.initializeGoogleSignIn(retriesLeft - 1), 200);
    }
  }

  private handleGoogleSignIn(response: { credential: string }): void {
    this.authService.loginWithGoogle({ credential: response.credential }).subscribe({
      next: (res) => {
        this.authService.setToken(res.token);
        this.redirectAfterLogin();
      },
      error: () => {
        this.errorMessage = 'Google sign-in failed. Please try again.';
      }
    });
  }

  private redirectAfterLogin(): void {
    this.router.navigate([this.authService.isAdmin() ? '/admin' : '/']);
  }
}
