package com.travelapp.service;

import org.springframework.stereotype.Service;

import com.travelapp.dto.AdminDashboardDTO;
import com.travelapp.entity.PaymentStatus;
import com.travelapp.repository.*;

@Service
public class AdminService {

    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;
    private final ListingRepository listingRepository;

    public AdminService(UserRepository userRepository,
            ListingRepository listingRepository,
            BookingRepository bookingRepository,
            PaymentRepository paymentRepository) {

             this.userRepository = userRepository;
             this.listingRepository = listingRepository;
             this.bookingRepository = bookingRepository;
             this.paymentRepository = paymentRepository;
     }

    public AdminDashboardDTO getDashboardStats() {

        long totalUsers = userRepository.count();
        long totalListings = listingRepository.count();  
        long totalBookings = bookingRepository.count();

        Double revenue = paymentRepository
                .findByStatus(PaymentStatus.SUCCESS)
                .stream()
                .mapToDouble(p -> p.getTotalAmount())
                .sum();

        return new AdminDashboardDTO(
                totalUsers,
                totalListings,
                totalBookings,
                revenue
        );
    }
}

