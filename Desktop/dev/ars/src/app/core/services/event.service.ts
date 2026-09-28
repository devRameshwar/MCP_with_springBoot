import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { EventItem, EventRequest } from '../../models/event.model';

@Injectable({
  providedIn: 'root'
})
export class EventService {

  constructor(private http: HttpClient) { }

  getAllEvents(): Observable<EventItem[]> {
    return this.http.get<EventItem[]>(`${environment.apiUrl}/events`);
  }

  createEvent(request: EventRequest): Observable<EventItem> {
    return this.http.post<EventItem>(`${environment.apiUrl}/admin/events`, request);
  }

  updateEvent(id: number, request: EventRequest): Observable<EventItem> {
    return this.http.put<EventItem>(`${environment.apiUrl}/admin/events/${id}`, request);
  }

  deleteEvent(id: number): Observable<void> {
    return this.http.delete<void>(`${environment.apiUrl}/admin/events/${id}`);
  }
}
