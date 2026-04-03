import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class FavoriteService {

  private api = 'http://localhost:8080/api/favorites';

  constructor(private http: HttpClient) {}

  addFavorite(id:number){
    return this.http.post(`${this.api}/${id}`,{});
  }

  removeFavorite(id:number){
    return this.http.delete(`${this.api}/${id}`);
  }

  getFavorites(){
    return this.http.get(this.api);
  }

}
