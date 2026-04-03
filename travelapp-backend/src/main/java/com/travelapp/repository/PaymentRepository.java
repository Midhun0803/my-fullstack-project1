package com.travelapp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.travelapp.dto.PaymentAdminDTO;
import com.travelapp.entity.Booking;
import com.travelapp.entity.Payment;
import com.travelapp.entity.PaymentStatus;

public interface PaymentRepository extends JpaRepository<Payment, Long> {

    Optional<Payment> findByOrderId(String orderId);

    Optional<Payment> findByPaymentId(String paymentId);

    List<Payment> findByBooking(Booking booking);

    List<Payment> findByStatus(PaymentStatus status);

    boolean existsByBookingId(Long bookingId);

    @Query("""
        SELECT SUM(p.totalAmount)
        FROM Payment p
        WHERE p.status = :status
        AND MONTH(p.booking.createdAt) = :month
        AND YEAR(p.booking.createdAt) = :year
    """)
    Double getMonthlyRevenue(PaymentStatus status, int month, int year);

    @Modifying
    @Transactional
    void deleteByBookingId(Long bookingId);

    @Query("""
        SELECT new com.travelapp.dto.PaymentAdminDTO(
            p.id,
            p.booking.id,
            p.booking.user.name,
            p.booking.listing.title,
            p.totalAmount,
            CAST(p.status as string)
        )
        FROM Payment p
        ORDER BY p.id DESC
    """)
    List<PaymentAdminDTO> findAllPayments();
    
    @Query("""
    		SELECT SUM(p.totalAmount)
    		FROM Payment p
    		WHERE p.booking.listing.host.id = :hostId
    		AND p.status='SUCCESS'
    		""")
    		Double getRevenueByHost(Long hostId);

}
