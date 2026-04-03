import { Component, OnInit } from '@angular/core';
import { BookingService } from '../../../core/services/booking.service';
import { Router } from '@angular/router';

@Component({
  selector: 'app-my-bookings',
  templateUrl: './my-bookings.component.html',
  styleUrls: ['./my-bookings.component.css']
})
export class MyBookingsComponent implements OnInit {

  bookings: any[] = [];
  loading = true;

constructor(
  private bookingService: BookingService,
  private router: Router
) {}

payNow(bookingId: number) {
  this.router.navigate(['/payment', bookingId]);
}
  ngOnInit(): void {
    this.loadBookings();
  }

  loadBookings() {
    this.bookingService.getMyBookings().subscribe({
      next: (res: any) => {
        console.log("BOOKINGS RESPONSE:", res); 
        this.bookings = res;
        this.loading = false;
      },
      error: (err) => {
        console.error(err);
        this.loading = false;
      }
    });
  }

  cancelBooking(id: number) {

    if (!confirm("Cancel this booking?")) return;

    this.bookingService.cancelBooking(id).subscribe({
      next: () => {
        alert("Booking cancelled");
        this.loadBookings();
      },
      error: (err) => console.error(err)
    });

  }
  

}
