import { Component, OnInit } from '@angular/core';
import { AdminService } from '../../../core/services/admin.service';

@Component({
  selector: 'app-transactions',
  templateUrl: './transactions.component.html',
  styleUrls: ['./transactions.component.css']
})
export class TransactionsComponent implements OnInit {

  transactions:any[]=[];

  constructor(private adminService:AdminService){}

  ngOnInit(){
    this.loadTransactions();
  }

  loadTransactions(){

    this.adminService.getTransactions().subscribe({

      next:(data)=>{
        console.log("Transactions:",data);
        this.transactions=data;
      },

      error:(err)=>{
        console.error(err);
      }

    });

  }

}
