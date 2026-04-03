package com.travelapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.travelapp.entity.Listing;
import com.travelapp.entity.Room;
import com.travelapp.repository.ListingRepository;
import com.travelapp.repository.RoomRepository;

@Service
public class RoomService {

    private final RoomRepository roomRepository;
    private final ListingRepository listingRepository;

    public RoomService(RoomRepository roomRepository,ListingRepository listingRepository){
         this.roomRepository = roomRepository;
         this.listingRepository = listingRepository;
    }

    public Room addRoom(Long listingId,Room room){

         Listing listing = listingRepository.findById(listingId)
               .orElseThrow();

                room.setListing(listing);

         return roomRepository.save(room);

    }

    public List<Room> getRooms(Long listingId){

         return roomRepository.findByListingId(listingId);

    }

}
