package com.travelapp.service;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.travelapp.dto.BookingRequest;
import com.travelapp.dto.BookingResponse;
import com.travelapp.dto.HostDashboardDTO;
import com.travelapp.entity.Booking;
import com.travelapp.entity.BookingStatus;
import com.travelapp.entity.Listing;
import com.travelapp.entity.Role;
import com.travelapp.entity.User;
import com.travelapp.repository.BookingRepository;
import com.travelapp.repository.ListingRepository;
import com.travelapp.repository.PaymentRepository;
import com.travelapp.repository.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final ListingRepository listingRepository;
    private final UserRepository userRepository;
    private final PaymentRepository paymentRepository;

    public BookingService(BookingRepository bookingRepository,
            ListingRepository listingRepository,
            UserRepository userRepository,
            PaymentRepository paymentRepository) {

            this.bookingRepository = bookingRepository;
            this.listingRepository = listingRepository;
            this.userRepository = userRepository;
            this.paymentRepository = paymentRepository;
     }

    public String createBooking(BookingRequest request, String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() != Role.USER) {
            throw new RuntimeException("Only USER can book listings");
        }

        Listing listing = listingRepository.findById(request.getListingId())
                .orElseThrow(() -> new RuntimeException("Listing not found"));

        
        if (request.getCheckIn().isAfter(request.getCheckOut()) ||
                request.getCheckIn().isEqual(request.getCheckOut())) {
            throw new RuntimeException("Invalid date range");
        }

       
        List<Booking> conflicts =
                bookingRepository.findOverlappingBookings(
                        listing.getId(),
                        request.getCheckIn(),
                        request.getCheckOut()
                );

        if (!conflicts.isEmpty()) {
            throw new RuntimeException("Selected dates are already booked");
        }

   
        long days = ChronoUnit.DAYS.between(
                request.getCheckIn(),
                request.getCheckOut()
        );

        double total = days * listing.getPricePerNight();

     
        Booking booking = new Booking();
        booking.setCheckIn(request.getCheckIn());
        booking.setCheckOut(request.getCheckOut());
        booking.setTotalPrice(total);
        booking.setStatus(BookingStatus.PENDING);
        booking.setCreatedAt(LocalDateTime.now());
        booking.setUser(user);
        booking.setListing(listing);

        bookingRepository.save(booking);

        return "Booking created successfully. Waiting for host confirmation.";
    }


    @Transactional
    public List<BookingResponse> getMyBookings(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return bookingRepository.findByUserId(user.getId())
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    public List<BookingResponse> getBookingsForHost(String email) {

        User host = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (host.getRole() != Role.HOST) {
            throw new RuntimeException("Only HOST can view host bookings");
        }

        return host.getListings()
                .stream()
                .flatMap(listing -> listing.getBookings().stream())
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }


    public String confirmBooking(Long bookingId, String email) {

        User host = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

      
        if (!booking.getListing().getHost().getId().equals(host.getId())) {
            throw new RuntimeException("You are not authorized to confirm this booking");
        }

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new RuntimeException("Cannot confirm cancelled booking");
        }

        booking.setStatus(BookingStatus.CONFIRMED);
        bookingRepository.save(booking);

        return "Booking confirmed successfully";
    }


    public String cancelBooking(Long bookingId, String email) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (!booking.getUser().getEmail().equals(email)) {
            throw new RuntimeException("Not authorized to cancel");
        }

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new RuntimeException("Booking already cancelled");
        }

        booking.setStatus(BookingStatus.CANCELLED);
        bookingRepository.save(booking);

        return "Booking cancelled successfully";
    }


    private BookingResponse mapToResponse(Booking booking) {

        boolean paymentDone =
                paymentRepository.existsByBookingId(booking.getId());

        return new BookingResponse(
                booking.getId(),
                booking.getListing().getTitle(),
                booking.getListing().getImageUrl(),
                booking.getCheckIn(),
                booking.getCheckOut(),
                booking.getTotalPrice(),
                booking.getStatus(),
                paymentDone
        );
    }
    
    public HostDashboardDTO getHostDashboard(String email){

        User host = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));
        
        System.out.println("Logged in host email: " + email);
        System.out.println("Host ID: " + host.getId());
        
        if(host.getRole() != Role.HOST){
            throw new RuntimeException("Only HOST can access the dashboard");
        }

        Long listings = listingRepository.countListingsByHost(host.getId());

        Long bookings = bookingRepository.countHostBookings(host.getId());

        Long pending = bookingRepository.countPendingBookings(host.getId());

        Double revenue = bookingRepository.calculateHostRevenue(host.getId());

        if(revenue == null) revenue = 0.0;

        return new HostDashboardDTO(
                listings,
                bookings,
                pending,
                revenue
        );
    }
    
    
}

