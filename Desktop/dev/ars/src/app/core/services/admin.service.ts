import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { RoleUpdateRequest, UserResponse } from '../../models/user.model';

@Injectable({
  providedIn: 'root'
})
export class AdminService {

  constructor(private http: HttpClient) { }

  getAllUsers(): Observable<UserResponse[]> {
    return this.http.get<UserResponse[]>(`${environment.apiUrl}/admin/users`);
  }

  updateUserRole(userId: number, request: RoleUpdateRequest): Observable<UserResponse> {
    return this.http.put<UserResponse>(`${environment.apiUrl}/admin/users/${userId}/role`, request);
  }
}
