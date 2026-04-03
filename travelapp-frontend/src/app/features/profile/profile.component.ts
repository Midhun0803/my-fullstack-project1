import { Component,OnInit } from '@angular/core';
import { ProfileService } from '../../core/services/profile.service';

@Component({
selector:'app-profile',
templateUrl:'./profile.component.html',
styleUrls:['./profile.component.css']
})
export class ProfileComponent implements OnInit{

profile:any={};

constructor(private profileService:ProfileService){}

ngOnInit(){

this.profileService.getProfile().subscribe(res=>{
this.profile=res;
});

}

update(){

this.profileService.updateProfile(this.profile)
.subscribe(()=>{
alert("Profile updated");
});

}

}
