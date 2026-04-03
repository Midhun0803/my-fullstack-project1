package com.travelapp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.travelapp.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Long>{

    List<Review> findByListingId(Long listingId);

    Optional<Review> findByUserIdAndListingId(Long userId, Long listingId);
}
