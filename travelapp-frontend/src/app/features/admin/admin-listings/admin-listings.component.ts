import { Component, OnInit } from '@angular/core';
import { AdminService } from '../../../core/services/admin.service';

@Component({
  selector: 'app-admin-listings',
  templateUrl: './admin-listings.component.html',
  styleUrls: ['./admin-listings.component.css']
})
export class AdminListingsComponent implements OnInit {

  listings:any[]=[];
  filteredListings:any[]=[];

  currentTab='pending';

  constructor(private adminService:AdminService){}

  ngOnInit(){
    this.loadListings();
  }

  loadListings(){

    this.adminService.getListings().subscribe({

      next:(data:any[])=>{

        console.log("Listings:",data);

        this.listings = data;

        this.filterListings();

      },

      error:(err)=>{
        console.error(err);
      }

    });

  }

  filterListings(){

    if(this.currentTab === 'pending'){

      this.filteredListings =
        this.listings.filter(l=>l.status === 'PENDING');

    }

    if(this.currentTab === 'approved'){

      this.filteredListings =
        this.listings.filter(l=>l.status === 'APPROVED');

    }

    if(this.currentTab === 'rejected'){

      this.filteredListings =
        this.listings.filter(l=>l.status === 'REJECTED');

    }

  }

  changeTab(tab:string){

    this.currentTab = tab;

    this.filterListings();

  }

  approveListing(id:number){

    this.adminService.approveListing(id).subscribe({

      next:()=>{
        alert("Listing approved");
        this.loadListings();
      },

      error:(err)=>{
        console.error(err);
      }

    });

  }

rejectListing(id:number){

const reason = prompt("Enter rejection reason");

if(!reason) return;

this.adminService.rejectListing(id, reason).subscribe({

next:()=>{
alert("Listing rejected");
this.loadListings();
},

error:(err)=>{
console.error(err);
}

});

}

  deleteListing(id:number){

    if(confirm("Delete listing?")){

      this.adminService.deleteListing(id).subscribe(()=>{
        this.loadListings();
      });

    }

  }

}