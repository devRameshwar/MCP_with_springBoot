export type PageKey = 'HOME' | 'ABOUT_US' | 'COMMITTEE';

export interface PageContent {
  pageKey: PageKey;
  content: string;
}

export interface PageContentRequest {
  content: string;
}
