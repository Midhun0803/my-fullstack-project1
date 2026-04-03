package com.travelapp.service;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import com.travelapp.dto.ListingResponse;
import com.travelapp.entity.Booking;
import com.travelapp.entity.Listing;
import com.travelapp.entity.ListingStatus;
import com.travelapp.entity.Role;
import com.travelapp.entity.User;
import com.travelapp.repository.BookingRepository;
import com.travelapp.repository.ListingRepository;
import com.travelapp.repository.PaymentRepository;
import com.travelapp.repository.UserRepository;

@Transactional
@Service
public class ListingService {

    private final ListingRepository listingRepository;
    private final UserRepository userRepository;
    private final BookingRepository bookingRepository;
    private final PaymentRepository paymentRepository;

    public ListingService(
            ListingRepository listingRepository,
            UserRepository userRepository,
            BookingRepository bookingRepository,
            PaymentRepository paymentRepository) {

        this.listingRepository = listingRepository;
        this.userRepository = userRepository;
        this.bookingRepository = bookingRepository;
        this.paymentRepository = paymentRepository;
    }

    public ListingResponse createListing(
            String title,
            String description,
            String location,
            Double pricePerNight,
            boolean wifi,
            boolean ac,
            boolean pool,
            boolean parking,
            MultipartFile image,
            String email){

        User host = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (host.getRole() != Role.HOST && host.getRole() != Role.ADMIN) {
            throw new RuntimeException("Only HOST or ADMIN can create listings");
        }

        try {

            String uploadDir = "uploads/";
            Files.createDirectories(Paths.get(uploadDir));

            String fileName = UUID.randomUUID() + "_" + image.getOriginalFilename();

            Path filePath = Paths.get(uploadDir + fileName);
            Files.write(filePath, image.getBytes());

            Listing listing = new Listing();
            listing.setTitle(title);
            listing.setDescription(description);
            listing.setLocation(location);
            listing.setPricePerNight(pricePerNight);
            listing.setImageUrl(fileName);
            listing.setCreatedAt(LocalDateTime.now());
            listing.setHost(host);
            listing.setWifi(wifi);
            listing.setAc(ac);
            listing.setPool(pool);
            listing.setParking(parking);
            listing.setStatus(ListingStatus.PENDING);

            Listing saved = listingRepository.save(listing);

            return mapToResponse(saved);

        } catch (Exception e) {
            throw new RuntimeException("Image upload failed");
        }
    }


    public List<ListingResponse> getAllListings() {

        return listingRepository
                .findByStatus(ListingStatus.APPROVED)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    public List<ListingResponse> searchByLocation(String location) {

        return listingRepository
                .findByLocationContainingIgnoreCaseAndStatus(location, ListingStatus.APPROVED)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }
    
    public void approveListing(Long id){

        Listing listing = listingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Listing not found"));

        listing.setStatus(ListingStatus.APPROVED);

        listingRepository.save(listing);
    }
    
    public void rejectListing(Long id){

        Listing listing = listingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Listing not found"));

        listing.setStatus(ListingStatus.REJECTED);

        listingRepository.save(listing);
    }


    public void deleteListing(Long id) {

        Listing listing = listingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Listing not found"));

        List<Booking> bookings = bookingRepository.findByListingId(id);

        for (Booking booking : bookings) {
            paymentRepository.deleteByBookingId(booking.getId());
        }

        bookingRepository.deleteByListing_Id(id);

        listingRepository.delete(listing);
    }


    public ListingResponse updateListing(
            Long id,
            String title,
            String description,
            String location,
            Double pricePerNight,
            boolean wifi,
            boolean ac,
            boolean pool,
            boolean parking,
            MultipartFile image,
            String email) {

        Listing listing = listingRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Listing not found"));

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (user.getRole() != Role.ADMIN &&
                !listing.getHost().getEmail().equals(email)) {
            throw new RuntimeException("You are not allowed to edit this listing");
        }

        listing.setTitle(title);
        listing.setDescription(description);
        listing.setLocation(location);
        listing.setPricePerNight(pricePerNight);

        listing.setWifi(wifi);
        listing.setAc(ac);
        listing.setPool(pool);
        listing.setParking(parking);

        // ⭐ IMPORTANT: host edits require admin reapproval
        if(user.getRole() == Role.HOST){
        	listing.setRejectionReason(null);
            listing.setStatus(ListingStatus.PENDING);
        }

        try {

            if (image != null && !image.isEmpty()) {

                String uploadDir = "uploads/";
                Files.createDirectories(Paths.get(uploadDir));

                String fileName = UUID.randomUUID() + "_" + image.getOriginalFilename();

                Path filePath = Paths.get(uploadDir + fileName);
                Files.write(filePath, image.getBytes());

                listing.setImageUrl(fileName);
            }

        } catch (Exception e) {
            throw new RuntimeException("Image upload failed");
        }

        Listing updated = listingRepository.save(listing);

        return mapToResponse(updated);
    }
    // 🔹 MAP ENTITY → DTO
    public ListingResponse mapToResponse(Listing listing) {

    	String imageUrl = listing.getImageUrl();

        return new ListingResponse(
                listing.getId(),
                listing.getTitle(),
                listing.getDescription(),
                listing.getLocation(),
                listing.getPricePerNight(),
                imageUrl,
                listing.getHost().getName(),
                listing.getHost().getEmail(),
                listing.getStatus(),
                listing.getRejectionReason()
        );
    }

    // 🔹 PAGINATION
    public Page<Listing> getAllListings(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return listingRepository.findAll(pageable);
    }

    public Page<Listing> searchByCity(String city, int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return listingRepository.findByLocationContainingIgnoreCase(city, pageable);
    }

    // 🔹 HOST LISTINGS
    public List<ListingResponse> getListingsByHost(String email) {

        User host = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Host not found"));

        List<Listing> listings = listingRepository.findByHost(host);

        return listings.stream()
                .map(this::mapToResponse)
                .toList();
    }
}
