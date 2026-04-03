import { Component, OnInit } from '@angular/core';
import { BookingService } from '../../../core/services/booking.service';

@Component({
  selector: 'app-host-bookings',
  templateUrl: './host-bookings.component.html',
  styleUrls: ['./host-bookings.component.css']
})
export class HostBookingsComponent implements OnInit {

  bookings: any[] = [];
  loading = true;

  constructor(private bookingService: BookingService) {}

  ngOnInit(): void {
    this.loadBookings();
    this.loadDashboard();
  }

  loadBookings() {
    this.bookingService.getHostBookings().subscribe({
      next: (res: any) => {
        this.bookings = res;
        this.loading = false;
      },
      error: (err) => console.error(err)
    });
  }

  confirmBooking(id: number) {

    if (!confirm("Confirm this booking?")) return;

    this.bookingService.confirmBooking(id).subscribe({
      next: () => {
        alert("Booking confirmed");
        this.loadBookings();
      },
      error: (err) => console.error(err)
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

  dashboard:any = {};

loadDashboard(){
this.bookingService.getHostDashboard().subscribe({
next:(res)=>{
this.dashboard = res;
}
});
}

}
