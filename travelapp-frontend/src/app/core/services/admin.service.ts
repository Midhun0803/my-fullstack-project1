import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
  providedIn: 'root'
})
export class AdminService {

  private baseUrl = "http://localhost:8080/api/admin";

  constructor(private http: HttpClient) {}

  // Dashboard
  getDashboard(){
    return this.http.get<any>(`${this.baseUrl}/dashboard`);
  }

  // Recent bookings
  getRecentBookings(){
    return this.http.get<any[]>(`${this.baseUrl}/recent-bookings`);
  }

  // Users
  getUsers(){
    return this.http.get<any[]>(`${this.baseUrl}/users`);
  }

  blockUser(id:number){
    return this.http.put(`${this.baseUrl}/users/block/${id}`,{}, {responseType:'text'});
  }

  unblockUser(id:number){
    return this.http.put(`${this.baseUrl}/users/unblock/${id}`,{}, {responseType:'text'});
  }

  // Hosts
  getHosts(){
    return this.http.get<any[]>(`${this.baseUrl}/hosts`);
  }

  // ⭐ GET ALL LISTINGS
  getListings(){
    return this.http.get<any[]>(`${this.baseUrl}/listings`);
  }

  // Approve listing
  approveListing(id:number){
    return this.http.put(`${this.baseUrl}/listings/${id}/approve`,{}, {responseType:'text'});
  }

  // Reject listing
rejectListing(id:number, reason:string){
  return this.http.put(
    `${this.baseUrl}/listings/${id}/reject?reason=${encodeURIComponent(reason)}`,
    {},
    {responseType:'text'}
  );
}

  // Delete listing
  deleteListing(id:number){
    return this.http.delete(`http://localhost:8080/api/listings/${id}`,{responseType:'text'});
  }

  // Bookings
  getBookings(){
    return this.http.get<any[]>(`${this.baseUrl}/bookings`);
  }

  // Transactions
  getTransactions(){
    return this.http.get<any[]>(`${this.baseUrl}/payments`);
  }

}