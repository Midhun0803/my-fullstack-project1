package com.travelapp.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.travelapp.entity.Review;
import com.travelapp.service.ReviewService;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService){
        this.reviewService = reviewService;
    }

    @PostMapping("/{listingId}")
    public Review addReview(
            @PathVariable Long listingId,
            @RequestBody Review request,
            Authentication auth){

        return reviewService.addReview(
                listingId,
                request.getRating(),
                request.getComment(),
                auth.getName()
        );
    }

    @GetMapping("/{listingId}")
    public List<Review> getReviews(@PathVariable Long listingId){
        return reviewService.getReviews(listingId);
    }
}
