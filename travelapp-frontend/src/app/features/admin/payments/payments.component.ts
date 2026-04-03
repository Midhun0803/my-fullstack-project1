import { Component, OnInit } from '@angular/core';
import { AdminService } from '../../../core/services/admin.service';

@Component({
  selector: 'app-payments',
  templateUrl: './payments.component.html'
})
export class PaymentsComponent implements OnInit {

  payments:any[]=[];

  constructor(private adminService:AdminService){}

  ngOnInit(){

    this.adminService.getTransactions().subscribe({

      next:(data:any[])=>{
        this.payments=data;
      },

      error:(err)=>{
        console.error(err);
      }

    });

  }

}
