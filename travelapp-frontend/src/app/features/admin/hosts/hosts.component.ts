import { Component, OnInit } from '@angular/core';
import { AdminService } from '../../../core/services/admin.service';

@Component({
  selector: 'app-hosts',
  templateUrl: './hosts.component.html',
  styleUrls: ['./hosts.component.css']
})
export class HostsComponent implements OnInit {

  hosts:any[]=[];

  constructor(private adminService:AdminService){}

  ngOnInit(){
    this.adminService.getHosts().subscribe({
      next:(data)=>{
        this.hosts=data;
      },
      error:(err)=>{
        console.error(err);
      }
    });
  }

}
