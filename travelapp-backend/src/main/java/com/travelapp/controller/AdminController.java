package com.travelapp.controller;

import java.util.List;
import java.util.Objects;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.travelapp.dto.AdminDashboardDTO;
import com.travelapp.dto.BookingAdminDTO;
import com.travelapp.dto.ListingResponse;
import com.travelapp.dto.PaymentAdminDTO;
import com.travelapp.dto.TopListingDTO;
import com.travelapp.entity.*;
import com.travelapp.repository.*;
import com.travelapp.service.AdminService;

@RestController
@RequestMapping("/api/admin")
public class AdminController {

    private final UserRepository userRepository;
    private final ListingRepository listingRepository;
    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;
    private final AdminService adminService;   

 
    public AdminController(UserRepository userRepository,
                           ListingRepository listingRepository,
                           BookingRepository bookingRepository,
                           PaymentRepository paymentRepository,
                           AdminService adminService) {

        this.userRepository = userRepository;
        this.listingRepository = listingRepository;
        this.bookingRepository = bookingRepository;
        this.paymentRepository = paymentRepository;
        this.adminService = adminService;
    }
    
    
    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers() {
        return ResponseEntity.ok(userRepository.findAll());
    }

    @GetMapping("/listings")
    public ResponseEntity<List<ListingResponse>> getAllListings() {

        return ResponseEntity.ok(
                listingRepository.findAll()
                        .stream()
                        .map(listing -> new ListingResponse(
                                listing.getId(),
                                listing.getTitle(),
                                listing.getDescription(),
                                listing.getLocation(),
                                listing.getPricePerNight(),
                                listing.getImageUrl(), // fix
                                listing.getHost().getName(),
                                listing.getHost().getEmail(),
                                listing.getStatus(),
                                listing.getRejectionReason()
                        ))
                        .toList()
        );
    }
  
    @GetMapping("/bookings")
    public ResponseEntity<List<Booking>> getAllBookings() {
        return ResponseEntity.ok(bookingRepository.findAll());
    }


    @GetMapping("/revenue")
    public ResponseEntity<Double> getTotalRevenue() {

        double total = paymentRepository.findAll()
                .stream()
                .filter(p -> p.getStatus() == PaymentStatus.SUCCESS)
                .mapToDouble(Payment::getTotalAmount)  
                .sum();

        return ResponseEntity.ok(total);
    }

   
    @DeleteMapping("/listing/{id}")
    public ResponseEntity<String> deleteListing(@PathVariable Long id) {

        Listing listing = listingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Listing not found"));

        listingRepository.delete(listing);

        return ResponseEntity.ok("Listing deleted successfully");
    }
    
    @GetMapping("/analytics/users/count")
    public ResponseEntity<Long> getTotalUsers() {
        return ResponseEntity.ok(userRepository.count());
    }
    
    @GetMapping("/analytics/bookings/count")
    public ResponseEntity<Long> getTotalBookings() {
        return ResponseEntity.ok(bookingRepository.count());
    }
    
    @GetMapping("/analytics/revenue/monthly")
    public ResponseEntity<Double> getMonthlyRevenue(
            @RequestParam int month,
            @RequestParam int year) {

        Double revenue = paymentRepository
                .getMonthlyRevenue(PaymentStatus.SUCCESS, month, year);

        return ResponseEntity.ok(revenue != null ? revenue : 0.0);
    }
    
    @GetMapping("/analytics/top-listings")
    public ResponseEntity<List<TopListingDTO>> getTopListings() {
        return ResponseEntity.ok(bookingRepository.findTopListings());
    }
    
    @GetMapping("/dashboard")
    public ResponseEntity<AdminDashboardDTO> dashboard() {

        return ResponseEntity.ok(
                adminService.getDashboardStats()
        );
    }
    
    @GetMapping("/recent-bookings")
    public ResponseEntity<List<BookingAdminDTO>> getRecentBookings() {
        return ResponseEntity.ok(
                bookingRepository.findRecentBookings()
        );
    }
    
    @GetMapping("/payments")
    public List<PaymentAdminDTO> getPayments() {
        return paymentRepository.findAllPayments();
    }
    
    @PutMapping("/users/block/{id}")
    public ResponseEntity<?> blockUser(@PathVariable Long id){

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setBlocked(true);

        userRepository.save(user);

        return ResponseEntity.ok("User blocked successfully");
    }
    
    @PutMapping("/users/unblock/{id}")
    public ResponseEntity<?> unblockUser(@PathVariable Long id){

        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setBlocked(false);

        userRepository.save(user);

        return ResponseEntity.ok("User unblocked successfully");
    }
    
    @PutMapping("/listings/{id}/approve")
    public ResponseEntity<?> approveListing(@PathVariable Long id){

        Listing listing = listingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Listing not found"));

        listing.setStatus(ListingStatus.APPROVED);

        listingRepository.save(listing);

        return ResponseEntity.ok("Listing approved");
    }
    
    @PutMapping("/listings/{id}/reject")
    public ResponseEntity<?> rejectListing(
            @PathVariable Long id,
            @RequestParam String reason){

        Listing listing = listingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Listing not found"));

        listing.setStatus(ListingStatus.REJECTED);
        listing.setRejectionReason(reason);

        listingRepository.save(listing);

        return ResponseEntity.ok("Listing rejected");
    }
    
    @GetMapping("/hosts")
    public ResponseEntity<List<User>> getHosts(){

        List<User> hosts = userRepository.findAll()
                .stream()
                .filter(user -> user.getRole() == Role.HOST)
                .toList();

        return ResponseEntity.ok(hosts);
    }
}
