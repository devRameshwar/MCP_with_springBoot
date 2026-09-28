export type Role = 'ADMIN' | 'USER';

export interface UserResponse {
  id: number;
  name: string;
  email: string;
  role: Role;
}

export interface RoleUpdateRequest {
  role: Role;
}
