import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { ListingService } from '../../../core/services/listing.service';
import { BookingService } from '../../../core/services/booking.service';
import { ReviewService } from '../../../core/services/review.service';
import { AuthService } from '../../../core/services/auth.service';

@Component({
selector:'app-listing-details',
templateUrl:'./listing-details.component.html',
styleUrls:['./listing-details.component.css']
})
export class ListingDetailsComponent implements OnInit{

listing:any;
reviews:any[]=[];
checkIn='';
checkOut='';

today:Date = new Date(); 

constructor(
  private route: ActivatedRoute,
  private listingService: ListingService,
  private bookingService: BookingService,
  private reviewService: ReviewService,
  private authService: AuthService
) {}

isUser(): boolean {
  return this.authService.getRole() === 'USER';
}

ngOnInit(){

const id = Number(this.route.snapshot.paramMap.get('id'));

this.listingService.getListings().subscribe((res:any[])=>{

this.listing = res.find((l:any)=>l.id === id);

});

this.loadReviews(id);

}

loadReviews(id:number){

this.reviewService.getReviews(id).subscribe((res:any)=>{
this.reviews = res;
});

}

book(){

const data={
listingId:this.listing.id,
checkIn:this.checkIn,
checkOut:this.checkOut
};

this.bookingService.createBooking(data).subscribe({

next:()=>{
alert("Booking created successfully");
},

error:(err)=>{
alert(err.error?.message || "Selected dates are already booked");
}

});

}

newReview = {
rating:'',
comment:''
};

submitReview(){

this.reviewService.addReview(this.listing.id,this.newReview)
.subscribe({

next:()=>{
alert("Review added successfully");
this.loadReviews(this.listing.id);

this.newReview={
rating:'',
comment:''
};

},

error:(err)=>{
alert("These dates are already booked. Please choose different dates.");
}

});

}

}