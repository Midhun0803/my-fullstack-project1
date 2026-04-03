import { Component, OnInit } from '@angular/core';
import { FavoriteService } from '../../core/services/favorite.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-favorites',
  templateUrl: './favorites.component.html',
  styleUrls: ['./favorites.component.css']
})
export class FavoritesComponent implements OnInit {

favorites:any[] = [];

constructor(
  private favoriteService:FavoriteService,
  private router:Router
){}

ngOnInit(){

this.loadFavorites();

}

loadFavorites(){

this.favoriteService.getFavorites().subscribe({

next:(res:any)=>{
this.favorites = res;
},

error:(err)=>{
console.error(err);
}

});

}

openListing(id:number){
this.router.navigate(['/listing',id]);
}

removeFavorite(id:number){

this.favoriteService.removeFavorite(id).subscribe({

next:()=>{
this.loadFavorites();
},

error:(err)=>{
console.error(err);
}

});

}

}
