export interface EventItem {
  id: number;
  title: string;
  description: string;
  eventDate: string;
  location: string;
}

export interface EventRequest {
  title: string;
  description: string;
  eventDate: string;
  location: string;
}
