import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { GalleryItem, GalleryItemRequest } from '../../models/gallery.model';

@Injectable({
  providedIn: 'root'
})
export class GalleryService {

  constructor(private http: HttpClient) { }

  getAllItems(): Observable<GalleryItem[]> {
    return this.http.get<GalleryItem[]>(`${environment.apiUrl}/gallery`);
  }

  createItem(request: GalleryItemRequest): Observable<GalleryItem> {
    return this.http.post<GalleryItem>(`${environment.apiUrl}/admin/gallery`, request);
  }

  updateItem(id: number, request: GalleryItemRequest): Observable<GalleryItem> {
    return this.http.put<GalleryItem>(`${environment.apiUrl}/admin/gallery/${id}`, request);
  }

  deleteItem(id: number): Observable<void> {
    return this.http.delete<void>(`${environment.apiUrl}/admin/gallery/${id}`);
  }
}
