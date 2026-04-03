import { Component, OnInit } from '@angular/core';
import { AdminService } from '../../../core/services/admin.service';

@Component({
  selector: 'app-bookings',
  templateUrl: './bookings.component.html',
  styleUrls: ['./bookings.component.css']
})
export class BookingsComponent implements OnInit {

  bookings:any[]=[];

  constructor(private adminService:AdminService){}

  ngOnInit(){

    this.adminService.getBookings().subscribe({
      next:(data:any[])=>{
        this.bookings=data;
      }
    });

  }

}
