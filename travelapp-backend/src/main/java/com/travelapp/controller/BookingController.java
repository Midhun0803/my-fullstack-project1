package com.travelapp.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.travelapp.dto.BookingRequest;
import com.travelapp.dto.BookingResponse;
import com.travelapp.dto.HostDashboardDTO;
import com.travelapp.service.BookingService;


@RestController
@RequestMapping("/api/bookings")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

   
    @PostMapping
    public ResponseEntity<?> createBooking(
            @RequestBody BookingRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                bookingService.createBooking(request, email)
        );
    }

  
    @GetMapping("/my")
    public ResponseEntity<List<BookingResponse>> myBookings(
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                bookingService.getMyBookings(email)
        );
    }

   
    @GetMapping("/host")
    public ResponseEntity<List<BookingResponse>> hostBookings(
            Authentication authentication) {

        String email = authentication.getName();

        return ResponseEntity.ok(
                bookingService.getBookingsForHost(email)
        );
    }
    
    @PostMapping("/confirm/{bookingId}")
    public ResponseEntity<?> confirm(
            @PathVariable Long bookingId,
            Authentication authentication) {

        String email = authentication.getName();

        bookingService.confirmBooking(bookingId, email);

        return ResponseEntity.ok(
                java.util.Map.of(
                        "success", true,
                        "message", "Booking confirmed successfully"
                )
        );
    }

    @PostMapping("/cancel/{bookingId}")
    public ResponseEntity<?> cancel(
            @PathVariable Long bookingId,
            Authentication authentication) {

        String email = authentication.getName();

        bookingService.cancelBooking(bookingId, email);

        return ResponseEntity.ok(
                java.util.Map.of(
                        "success", true,
                        "message", "Booking cancelled successfully"
                )
        );
    }
    
    @GetMapping("/host/dashboard")
    public HostDashboardDTO getHostDashboard(Authentication auth){

    return bookingService.getHostDashboard(auth.getName());

    }
}
