package com.travelapp.controller;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.travelapp.dto.HostProfileDTO;
import com.travelapp.entity.User;
import com.travelapp.repository.BookingRepository;
import com.travelapp.repository.ListingRepository;
import com.travelapp.repository.PaymentRepository;
import com.travelapp.repository.UserRepository;

@RestController
@RequestMapping("/api/host")
public class HostController {

    private final UserRepository userRepository;
    private final ListingRepository listingRepository;
    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;

    public HostController(UserRepository userRepository,
                          ListingRepository listingRepository,
                          BookingRepository bookingRepository,
                          PaymentRepository paymentRepository) {

        this.userRepository = userRepository;
        this.listingRepository = listingRepository;
        this.bookingRepository = bookingRepository;
        this.paymentRepository = paymentRepository;
    }

    @GetMapping("/profile")
    public HostProfileDTO getHostProfile(Authentication authentication) {

        String email = authentication.getName();

        User host = userRepository.findByEmail(email)
                .orElseThrow();

        Long listings = listingRepository.countByHost(host);

        Long bookings = bookingRepository.countBookingsByHost(host.getId());

        Double revenue = paymentRepository.getRevenueByHost(host.getId());

        return new HostProfileDTO(
                host.getName(),
                host.getEmail(),
                listings,
                bookings,
                revenue
        );
    }
}
