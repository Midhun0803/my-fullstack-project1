import { Component, OnInit } from '@angular/core';
import { AdminService } from '../../../core/services/admin.service';

@Component({
  selector: 'app-admin-dashboard',
  templateUrl: './admin-dashboard.component.html',
  styleUrls: ['./admin-dashboard.component.css']
})
export class AdminDashboardComponent implements OnInit {

  stats:any;
  bookings:any[]=[];

  constructor(private adminService:AdminService){}

  ngOnInit(): void {

    this.adminService.getDashboard().subscribe({
      next:(res)=>{
        this.stats = res;
      }
    });

    this.adminService.getRecentBookings().subscribe({
      next:(data:any[])=>{
        this.bookings = data;
      }
    });

  }

}
