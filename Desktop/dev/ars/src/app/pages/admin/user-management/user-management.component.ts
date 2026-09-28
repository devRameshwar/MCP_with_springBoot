import { Component, OnInit } from '@angular/core';
import { AdminService } from '../../../core/services/admin.service';
import { Role, UserResponse } from '../../../models/user.model';

@Component({
  selector: 'app-user-management',
  templateUrl: './user-management.component.html',
  styleUrls: ['./user-management.component.css']
})
export class UserManagementComponent implements OnInit {
  users: UserResponse[] = [];
  errorMessage = '';
  loading = true;

  constructor(private adminService: AdminService) {}

  ngOnInit(): void {
    this.loadUsers();
  }

  onRoleChange(user: UserResponse, role: Role): void {
    if (role === user.role) {
      return;
    }
    this.errorMessage = '';
    this.adminService.updateUserRole(user.id, { role }).subscribe({
      next: (updated) => {
        user.role = updated.role;
      },
      error: () => {
        this.errorMessage = `Failed to update role for ${user.email}.`;
      }
    });
  }

  private loadUsers(): void {
    this.loading = true;
    this.adminService.getAllUsers().subscribe({
      next: (users) => {
        this.users = users;
        this.loading = false;
      },
      error: () => {
        this.errorMessage = 'Failed to load users.';
        this.loading = false;
      }
    });
  }
}
