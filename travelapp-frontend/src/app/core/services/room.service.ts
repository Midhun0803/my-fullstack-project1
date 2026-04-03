import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({
providedIn:'root'
})
export class RoomService {

api="http://localhost:8080/api/rooms";

constructor(private http:HttpClient){}

addRoom(listingId:number,data:any){
return this.http.post(`${this.api}/${listingId}`,data);
}

getRooms(listingId:number){
return this.http.get(`${this.api}/${listingId}`);
}

}
