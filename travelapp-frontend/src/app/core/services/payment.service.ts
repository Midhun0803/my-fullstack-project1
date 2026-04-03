import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { environment } from '../../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class PaymentService {

  private apiUrl = environment.apiUrl + '/api/payments';

  constructor(private http: HttpClient) {}

  createPayment(bookingId: number) {
    return this.http.post<any>(`${this.apiUrl}/create/${bookingId}`, {});
  }

  paymentSuccess(paymentId: number) {
    return this.http.post(`${this.apiUrl}/success/${paymentId}`, {}, {responseType:'text'});
  }

  paymentFailed(paymentId: number) {
    return this.http.post(`${this.apiUrl}/failed/${paymentId}`, {}, {responseType:'text'});
  }

}

