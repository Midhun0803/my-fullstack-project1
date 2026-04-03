import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';

@Injectable({providedIn:'root'})
export class ProfileService{

api="http://localhost:8080/api/profile";

constructor(private http:HttpClient){}

getProfile(){
return this.http.get(this.api);
}

updateProfile(data:any){
return this.http.put(this.api,data);
}

}
