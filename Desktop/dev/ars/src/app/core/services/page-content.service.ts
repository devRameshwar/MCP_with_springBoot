import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { PageContent, PageContentRequest, PageKey } from '../../models/page-content.model';

@Injectable({
  providedIn: 'root'
})
export class PageContentService {

  constructor(private http: HttpClient) { }

  getContent(pageKey: PageKey): Observable<PageContent> {
    return this.http.get<PageContent>(`${environment.apiUrl}/pages/${pageKey}`);
  }

  updateContent(pageKey: PageKey, request: PageContentRequest): Observable<PageContent> {
    return this.http.put<PageContent>(`${environment.apiUrl}/admin/pages/${pageKey}`, request);
  }
}
