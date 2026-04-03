package com.travelapp.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.travelapp.entity.*;
import com.travelapp.repository.*;

@Service
public class ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ListingRepository listingRepository;

    public ReviewService(
            ReviewRepository reviewRepository,
            UserRepository userRepository,
            ListingRepository listingRepository) {

        this.reviewRepository = reviewRepository;
        this.userRepository = userRepository;
        this.listingRepository = listingRepository;
    }

    public Review addReview(Long listingId, int rating, String comment, String email){

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Listing listing = listingRepository.findById(listingId)
                .orElseThrow(() -> new RuntimeException("Listing not found"));

        if(reviewRepository.findByUserIdAndListingId(user.getId(), listingId).isPresent()){
            throw new RuntimeException("You already reviewed this hotel");
        }

        Review review = new Review();
        review.setRating(rating);
        review.setComment(comment);
        review.setCreatedAt(LocalDateTime.now());
        review.setUser(user);
        review.setListing(listing);

        return reviewRepository.save(review);
    }

    public List<Review> getReviews(Long listingId){
        return reviewRepository.findByListingId(listingId);
    }
}

