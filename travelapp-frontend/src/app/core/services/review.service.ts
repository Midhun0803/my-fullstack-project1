import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class ReviewService {

  private api = 'http://localhost:8080/api/reviews';

  constructor(private http:HttpClient){}

  getReviews(listingId:number){
    return this.http.get<any[]>(`${this.api}/${listingId}`);
  }

  addReview(listingId:number,data:any){
    return this.http.post(`${this.api}/${listingId}`,data);
  }
}
