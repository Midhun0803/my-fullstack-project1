package com.travelapp.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.travelapp.entity.Room;
import com.travelapp.service.RoomService;

@RestController
@RequestMapping("/api/rooms")
public class RoomController {

     private final RoomService roomService;

     public RoomController(RoomService roomService){
          this.roomService = roomService;
     }

     @PostMapping("/{listingId}")
     public Room addRoom(@PathVariable Long listingId,@RequestBody Room room){
          return roomService.addRoom(listingId,room);
     }

     @GetMapping("/{listingId}")
     public List<Room> getRooms(@PathVariable Long listingId){
          return roomService.getRooms(listingId);
     }

}
