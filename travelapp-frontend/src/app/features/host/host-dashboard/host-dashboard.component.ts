import { Component, OnInit } from '@angular/core';
import { BookingService } from '../../../core/services/booking.service';

@Component({
  selector: 'app-host-dashboard',
  templateUrl: './host-dashboard.component.html',
  styleUrls: ['./host-dashboard.component.css']
})
export class HostDashboardComponent implements OnInit {

  dashboard: any = {
    totalListings: 0,
    totalBookings: 0,
    pendingBookings: 0,
    totalRevenue: 0
  };

  constructor(private bookingService: BookingService) {}

  ngOnInit(): void {
    this.loadDashboard();
  }

  loadDashboard(): void {

    this.bookingService.getHostDashboard().subscribe({

      next: (res: any) => {
        this.dashboard = res;
      },

      error: (err: any) => {
        console.error(err);
      }

    });

  }

}
