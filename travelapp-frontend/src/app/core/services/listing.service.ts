import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class ListingService {

  private apiUrl = 'http://localhost:8080/api/listings';

  constructor(private http: HttpClient) {}

createListing(formData: FormData) {

  const token = localStorage.getItem('token');

  return this.http.post(this.apiUrl, formData, {
    headers: {
      Authorization: `Bearer ${token}`
    }
  });



}

  getListings(): Observable<any> {
    return this.http.get<any>(this.apiUrl);
  }

  getMyListings(): Observable<any> {

  const token = localStorage.getItem('token');

  return this.http.get(`${this.apiUrl}/my`, {
    headers: {
      Authorization: `Bearer ${token}`
    }
  });

}

deleteListing(id: number): Observable<any> {

  const token = localStorage.getItem('token');

  return this.http.delete(`${this.apiUrl}/${id}`, {
    headers: {
      Authorization: `Bearer ${token}`
    },
    responseType: 'text'
  });
}

  updateListing(id:number, formData:FormData): Observable<any>{

    const token = localStorage.getItem('token');

    return this.http.put(`${this.apiUrl}/${id}`, formData, {
      headers: {
        Authorization: `Bearer ${token}`
      }
    });
  }

  searchListings(location: string) {
  return this.http.get<any>(`${this.apiUrl}/search?location=${location}`);
}

filterListings(filters:any){

const params:any={};

if(filters.location) params.location=filters.location;
if(filters.wifi) params.wifi=true;
if(filters.ac) params.ac=true;
if(filters.pool) params.pool=true;
if(filters.parking) params.parking=true;
if(filters.maxPrice) params.maxPrice=filters.maxPrice;

return this.http.get<any>(
this.apiUrl+"/filter",
{params}
);

}
getHostProfile(){
  return this.http.get<any>("http://localhost:8080/api/host/profile");
}
}

