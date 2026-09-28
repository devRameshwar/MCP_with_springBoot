import { Component } from '@angular/core';
import { AuthService } from '../../core/services/auth.service';

@Component({
  selector: 'app-forgot-password',
  templateUrl: './forgot-password.component.html',
  styleUrls: ['./forgot-password.component.css']
})
export class ForgotPasswordComponent {
  email = '';
  submitted = false;
  errorMessage = '';

  constructor(private authService: AuthService) {}

  onSubmit(): void {
    this.errorMessage = '';
    this.authService.forgotPassword({ email: this.email }).subscribe({
      next: () => {
        this.submitted = true;
      },
      error: () => {
        this.errorMessage = 'Something went wrong. Please try again.';
      }
    });
  }
}
