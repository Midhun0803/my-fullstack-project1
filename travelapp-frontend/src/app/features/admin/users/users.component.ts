import { Component, OnInit } from '@angular/core';
import { AdminService } from '../../../core/services/admin.service';

@Component({
  selector: 'app-users',
  templateUrl: './users.component.html',
  styleUrls: ['./users.component.css']
})
export class UsersComponent implements OnInit {

  users:any[]=[];

  constructor(private adminService:AdminService){}

  ngOnInit(){

    this.adminService.getUsers().subscribe({
      next:(data:any[])=>{
        this.users=data;
      }
    });

  }

  loadUsers(){
  this.adminService.getUsers().subscribe({
    next:(data:any[])=>{
      this.users = data;
    }
  });
}

  blockUser(id:number){

  if(confirm("Block this user?")){

    this.adminService.blockUser(id).subscribe({
      next:()=>{
        alert("User blocked successfully");
        this.loadUsers();
      },
      error:(err)=>{
        console.error(err);
      }
    });

  }

}

unblockUser(id:number){

  if(confirm("Unblock this user?")){

    this.adminService.unblockUser(id).subscribe({
      next:()=>{
        alert("User unblocked successfully");
        this.loadUsers();
      },
      error:(err)=>{
        console.error(err);
      }
    });

  }

}

}
