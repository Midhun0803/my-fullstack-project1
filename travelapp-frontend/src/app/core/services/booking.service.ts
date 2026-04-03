import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class BookingService {

  private apiUrl = environment.apiUrl + '/api/bookings';

  constructor(private http: HttpClient) {}

  // CREATE BOOKING
createBooking(data: any) {
  return this.http.post(this.apiUrl, data, { responseType: 'text' });
}

  // USER BOOKINGS
  getMyBookings() {
    return this.http.get<any[]>(this.apiUrl + '/my');
  }

  cancelBooking(id: number) {
    return this.http.post(this.apiUrl + '/cancel/' + id, {});
  }

  // HOST BOOKINGS
  getHostBookings() {
    return this.http.get<any[]>(this.apiUrl + '/host');
  }

  confirmBooking(id: number) {
    return this.http.post(this.apiUrl + '/confirm/' + id, {});
  }

  getHostDashboard(){
  return this.http.get("http://localhost:8080/api/bookings/host/dashboard");
 }

}
