import { Component, OnInit } from '@angular/core';
import { ListingService } from '../../core/services/listing.service';
import { BookingService } from '../../core/services/booking.service';
import { AuthService } from '../../core/services/auth.service';
import { environment } from '../../../environments/environment';
import { ReviewService } from '../../core/services/review.service';
import { Router } from '@angular/router';
import { FavoriteService } from 'src/app/core/services/favorite.service';

@Component({
  selector: 'app-home',
  templateUrl: './home.component.html',
  styleUrls: ['./home.component.css']
})
export class HomeComponent implements OnInit {

  searchLocation: string = '';
  listings: any[] = [];
  loading = true;
  

  imageBaseUrl = environment.apiUrl + '/uploads/';

  // date inputs
  checkInDates: { [key: number]: string } = {};
  checkOutDates: { [key: number]: string } = {};

  // reviews
 reviews: { [key: number]: any[] } = {};
newReview: { [key: number]: any } = {};
favoriteIds: number[] = [];

constructor(
  private listingService: ListingService,
  private bookingService: BookingService,
  private authService: AuthService,
  private reviewService: ReviewService,
  private favoriteService: FavoriteService,
  private router: Router
) {}

ngOnInit(): void {
  this.getListings();
  this.loadFavorites();
}
  getListings() {

    this.listingService.getListings().subscribe({

      next: (res: any) => {

        this.listings = res;
        this.loading = false;

        // 🔥 Initialize review form + load reviews
        this.listings.forEach((listing: any) => {

          if (!this.newReview[listing.id]) {
            this.newReview[listing.id] = {
              rating: '',
              comment: ''
            };
          }

          this.loadReviews(listing.id);

        });

      },

      error: () => {
        this.loading = false;
      }

    });
  }

  loadFavorites(){

this.favoriteService.getFavorites().subscribe({

next:(res:any)=>{

this.favoriteIds = res.map((f:any)=>f.listing.id);

},

error:(err)=>{
console.error(err);
}

});

}

  isUser(): boolean {
    return this.authService.getRole() === 'USER';
  }

  bookListing(listingId: number) {

    const checkIn = this.checkInDates[listingId];
    const checkOut = this.checkOutDates[listingId];

    if (!checkIn || !checkOut) {
      alert("Please select check-in and check-out dates");
      return;
    }

    const bookingData = {
      listingId: listingId,
      checkIn: checkIn,
      checkOut: checkOut
    };

    this.bookingService.createBooking(bookingData).subscribe({

      next: (res: any) => {
        alert(res || "Booking created successfully");
      },

      error: (err: any) => {
        alert(err.error?.message || "Booking failed");
      }

    });

  }

  searchListings() {

    if (!this.searchLocation) {
      this.getListings();
      return;
    }

    this.listingService.searchListings(this.searchLocation).subscribe({

      next: (res: any) => {

        this.listings = res;

        // initialize review form again
        this.listings.forEach((listing: any) => {

          if (!this.newReview[listing.id]) {
            this.newReview[listing.id] = {
              rating: '',
              comment: ''
            };
          }

          this.loadReviews(listing.id);

        });

      },

      error: (err) => {
        console.error(err);
      }

    });

  }

  loadReviews(listingId: number) {

    this.reviewService.getReviews(listingId).subscribe({

      next: (res: any) => {
        this.reviews[listingId] = res;
      },

      error: (err) => {
        console.error(err);
      }

    });

  }

  submitReview(listingId: number) {

    const review = this.newReview[listingId];

    if (!review) {
      alert("Review form not ready");
      return;
    }

    if (!review.rating) {
      alert("Please select rating");
      return;
    }

    this.reviewService.addReview(listingId, review).subscribe({

      next: () => {

        alert("Review added");

        // reset form
        this.newReview[listingId] = {
          rating: '',
          comment: ''
        };

        this.loadReviews(listingId);

      },

      error: (err) => {
        alert(err.error?.message || "Failed to add review");
      }

    });

  }

openListing(id:number){
  this.router.navigate(['/listing', id]);
}

filters = {
wifi:false,
ac:false,
pool:false,
parking:false,
maxPrice:null
};

applyFilters(){

this.listingService.filterListings(this.filters).subscribe({

next:(res:any)=>{
this.listings=res;
},

error:(err)=>{
console.error(err);
}

});

}

toggleFavorite(id:number,event:any){

event.stopPropagation();

if(this.favoriteIds.includes(id)){

this.favoriteService.removeFavorite(id).subscribe({

next:()=>{
this.favoriteIds = this.favoriteIds.filter(f=>f!==id);
},

error:(err)=>{
console.error(err);
}

});

}else{

this.favoriteService.addFavorite(id).subscribe({

next:()=>{
this.favoriteIds.push(id);
},

error:(err)=>{
console.error(err);
}

});

}

}

}



