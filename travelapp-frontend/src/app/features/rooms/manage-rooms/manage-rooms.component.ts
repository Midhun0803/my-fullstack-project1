import { Component,OnInit } from '@angular/core';
import { RoomService } from '../../../core/services/room.service';
import { ActivatedRoute } from '@angular/router';

@Component({
selector:'app-manage-rooms',
templateUrl:'./manage-rooms.component.html'
})
export class ManageRoomsComponent implements OnInit{

rooms:any[]=[];

room={
roomType:'',
price:'',
totalRooms:'',
availableRooms:''
};

listingId!:number;

constructor(
private roomService:RoomService,
private route:ActivatedRoute
){}

ngOnInit(){

this.listingId = Number(this.route.snapshot.paramMap.get('id'));

this.loadRooms();

}

loadRooms(){

this.roomService.getRooms(this.listingId)
.subscribe((res:any)=>{
this.rooms=res;
});

}

addRoom(){

this.roomService.addRoom(this.listingId,this.room)
.subscribe(()=>{
this.loadRooms();
});

}

}
