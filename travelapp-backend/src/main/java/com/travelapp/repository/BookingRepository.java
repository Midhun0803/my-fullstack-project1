package com.travelapp.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import com.travelapp.dto.BookingAdminDTO;
import com.travelapp.dto.TopListingDTO;
import com.travelapp.entity.Booking;

public interface BookingRepository extends JpaRepository<Booking, Long> {

    List<Booking> findByUserId(Long userId);

    List<Booking> findByListingId(Long listingId);

    void deleteByListing_Id(Long listingId);

    @Modifying
    @Transactional
    @Query("DELETE FROM Booking b WHERE b.listing.id = :listingId")
    void deleteBookingsByListingId(@Param("listingId") Long listingId);

    List<Booking> findByListingIdAndCheckInLessThanAndCheckOutGreaterThan(
            Long listingId,
            LocalDate checkOut,
            LocalDate checkIn
    );

    @Query("""
            SELECT b FROM Booking b
            WHERE b.listing.id = :listingId
            AND b.status != 'CANCELLED'
            AND b.checkIn < :checkOut
            AND b.checkOut > :checkIn
            """)
    List<Booking> findOverlappingBookings(
            @Param("listingId") Long listingId,
            @Param("checkIn") LocalDate checkIn,
            @Param("checkOut") LocalDate checkOut
    );

    @Query("""
            SELECT new com.travelapp.dto.TopListingDTO(b.listing.title, COUNT(b))
            FROM Booking b
            GROUP BY b.listing.title
            ORDER BY COUNT(b) DESC
            """)
    List<TopListingDTO> findTopListings();

    List<Booking> findTop5ByOrderByIdDesc();

    @Query("""
            SELECT new com.travelapp.dto.BookingAdminDTO(
            b.id,
            b.user.name,
            b.listing.title,
            CAST(b.status as string)
            )
            FROM Booking b
            ORDER BY b.id DESC
            """)
    List<BookingAdminDTO> findRecentBookings();

    @Query("""
            SELECT COUNT(b)
            FROM Booking b
            WHERE b.listing.host.id = :hostId
            """)
    Long countHostBookings(@Param("hostId") Long hostId);

    @Query("""
            SELECT SUM(b.totalPrice)
            FROM Booking b
            WHERE b.listing.host.id = :hostId
            AND b.status = 'CONFIRMED'
            """)
    Double calculateHostRevenue(@Param("hostId") Long hostId);

    @Query("""
            SELECT COUNT(b)
            FROM Booking b
            WHERE b.listing.host.id = :hostId
            AND b.status = 'PENDING'
            """)
    Long countPendingBookings(@Param("hostId") Long hostId);


    @Query("""
            SELECT COUNT(b)
            FROM Booking b
            WHERE b.listing.host.id = :hostId
            """)
    Long countBookingsByHost(@Param("hostId") Long hostId);

}