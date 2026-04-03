package com.travelapp.controller;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.travelapp.dto.ListingResponse;
import com.travelapp.entity.Listing;
import com.travelapp.entity.ListingStatus;
import com.travelapp.repository.ListingRepository;
import com.travelapp.service.ListingService;

@RestController
@RequestMapping("/api/listings")
@CrossOrigin
public class ListingController {

    private final ListingService listingService;
    private final ListingRepository listingRepository;

    public ListingController(ListingService listingService,
                             ListingRepository listingRepository) {
        this.listingService = listingService;
        this.listingRepository = listingRepository;
    }

    @PreAuthorize("hasRole('HOST')")
    @PostMapping(consumes = "multipart/form-data")
    public ResponseEntity<ListingResponse> createListing(

            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String location,
            @RequestParam Double pricePerNight,

            @RequestParam(defaultValue = "false") boolean wifi,
            @RequestParam(defaultValue = "false") boolean ac,
            @RequestParam(defaultValue = "false") boolean pool,
            @RequestParam(defaultValue = "false") boolean parking,

            @RequestParam MultipartFile image,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                listingService.createListing(
                        title,
                        description,
                        location,
                        pricePerNight,
                        wifi,
                        ac,
                        pool,
                        parking,
                        image,
                        email
                )
        );
    }

    @GetMapping
    public ResponseEntity<List<ListingResponse>> getListings() {

        return ResponseEntity.ok(
                listingService.getAllListings()
        );
    }

    @GetMapping("/pending")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ListingResponse>> getPendingListings() {

        List<ListingResponse> listings = listingRepository
                .findByStatus(ListingStatus.PENDING)
                .stream()
                .map(listingService::mapToResponse)
                .toList();

        return ResponseEntity.ok(listings);
    }

    @GetMapping("/search")
    public ResponseEntity<List<ListingResponse>> search(
            @RequestParam String location) {

        return ResponseEntity.ok(
                listingService.searchByLocation(location)
        );
    }

    @PutMapping("/approve/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> approveListing(@PathVariable Long id) {

        listingService.approveListing(id);

        return ResponseEntity.ok("Listing approved");
    }

    @PutMapping("/reject/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> rejectListing(@PathVariable Long id) {

        listingService.rejectListing(id);

        return ResponseEntity.ok("Listing rejected");
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('HOST') or hasRole('ADMIN')")
    public ResponseEntity<?> deleteListing(@PathVariable Long id) {

        listingService.deleteListing(id);

        return ResponseEntity.ok("Listing deleted successfully");
    }

    @GetMapping("/my")
    @PreAuthorize("hasRole('HOST')")
    public ResponseEntity<List<ListingResponse>> getMyListings(
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                listingService.getListingsByHost(email)
        );
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('HOST') or hasRole('ADMIN')")
    public ResponseEntity<ListingResponse> updateListing(

            @PathVariable Long id,

            @RequestParam String title,
            @RequestParam String description,
            @RequestParam String location,
            @RequestParam Double pricePerNight,

            @RequestParam(defaultValue = "false") boolean wifi,
            @RequestParam(defaultValue = "false") boolean ac,
            @RequestParam(defaultValue = "false") boolean pool,
            @RequestParam(defaultValue = "false") boolean parking,

            @RequestParam(required = false) MultipartFile image,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                listingService.updateListing(
                        id,
                        title,
                        description,
                        location,
                        pricePerNight,
                        wifi,
                        ac,
                        pool,
                        parking,
                        image,
                        email
                )
        );
    }
    
    @GetMapping("/filter")
    public ResponseEntity<List<ListingResponse>> filterListings(

            @RequestParam(required = false) String location,
            @RequestParam(required = false) Boolean wifi,
            @RequestParam(required = false) Boolean ac,
            @RequestParam(required = false) Boolean pool,
            @RequestParam(required = false) Boolean parking,
            @RequestParam(required = false) Double maxPrice) {

        List<Listing> listings = listingRepository.filterListings(
                location,
                wifi,
                ac,
                pool,
                parking,
                maxPrice
        );

        List<ListingResponse> response = listings
                .stream()
                .map(listingService::mapToResponse)
                .toList();

        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/approved")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ListingResponse>> getApprovedListings(){

        List<ListingResponse> listings = listingRepository
                .findByStatus(ListingStatus.APPROVED)
                .stream()
                .map(listingService::mapToResponse)
                .toList();

        return ResponseEntity.ok(listings);
    }
    
    @GetMapping("/rejected")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ListingResponse>> getRejectedListings(){

        List<ListingResponse> listings = listingRepository
                .findByStatus(ListingStatus.REJECTED)
                .stream()
                .map(listingService::mapToResponse)
                .toList();

        return ResponseEntity.ok(listings);
    }

}

