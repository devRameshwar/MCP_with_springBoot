import { Component } from '@angular/core';
import { ContactService } from '../../core/services/contact.service';

@Component({
  selector: 'app-contact-us',
  templateUrl: './contact-us.component.html',
  styleUrls: ['./contact-us.component.css']
})
export class ContactUsComponent {
  name = '';
  email = '';
  message = '';
  submitted = false;
  errorMessage = '';

  constructor(private contactService: ContactService) {}

  onSubmit(): void {
    this.errorMessage = '';
    this.contactService.submit({ name: this.name, email: this.email, message: this.message }).subscribe({
      next: () => {
        this.submitted = true;
        this.name = '';
        this.email = '';
        this.message = '';
      },
      error: () => {
        this.errorMessage = 'Something went wrong. Please try again.';
      }
    });
  }
}
