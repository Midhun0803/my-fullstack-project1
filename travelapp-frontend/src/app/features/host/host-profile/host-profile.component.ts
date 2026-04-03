import { Component, OnInit } from '@angular/core';
import { ListingService } from '../../../core/services/listing.service';

@Component({
selector:'app-host-profile',
templateUrl:'./host-profile.component.html',
styleUrls:['./host-profile.component.css']
})
export class HostProfileComponent implements OnInit{

profile:any;

constructor(private listingService:ListingService){}

ngOnInit(){

this.listingService.getHostProfile().subscribe(res=>{
this.profile=res;
});

}

}
