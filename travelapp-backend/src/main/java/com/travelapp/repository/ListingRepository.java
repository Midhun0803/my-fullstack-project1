package com.travelapp.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.travelapp.entity.Listing;
import com.travelapp.entity.ListingStatus;
import com.travelapp.entity.User;

public interface ListingRepository extends JpaRepository<Listing, Long> {

    List<Listing> findByLocationContainingIgnoreCase(String location);

    Page<Listing> findByLocationContainingIgnoreCase(String location, Pageable pageable);

    @Query("""
            SELECT COUNT(l)
            FROM Listing l
            WHERE l.host.id = :hostId
            """)
    Long countListingsByHost(@Param("hostId") Long hostId);

    List<Listing> findByHost(User host);

    @Query("""
    		SELECT l FROM Listing l
    		WHERE (:location IS NULL OR LOWER(l.location) LIKE LOWER(CONCAT('%', :location, '%')))
    		AND (:wifi IS NULL OR l.wifi = :wifi)
    		AND (:ac IS NULL OR l.ac = :ac)
    		AND (:pool IS NULL OR l.pool = :pool)
    		AND (:parking IS NULL OR l.parking = :parking)
    		AND (:maxPrice IS NULL OR l.pricePerNight <= :maxPrice)
    		""")
    		List<Listing> filterListings(
    		        @Param("location") String location,
    		        @Param("wifi") Boolean wifi,
    		        @Param("ac") Boolean ac,
    		        @Param("pool") Boolean pool,
    		        @Param("parking") Boolean parking,
    		        @Param("maxPrice") Double maxPrice
    		);

    List<Listing> findByStatus(ListingStatus status);

    List<Listing> findByLocationContainingIgnoreCaseAndStatus(String location, ListingStatus status);

    Long countByHost(User host);

}