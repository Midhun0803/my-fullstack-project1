package com.travelapp.service;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.travelapp.entity.*;
import com.travelapp.repository.*;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final BookingRepository bookingRepository;

    public PaymentService(PaymentRepository paymentRepository,
                          BookingRepository bookingRepository) {
        this.paymentRepository = paymentRepository;
        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public Payment createPayment(Long bookingId, String email) {

        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new RuntimeException("Booking not found"));

        if (!booking.getUser().getEmail().equals(email)) {
            throw new RuntimeException("Unauthorized");
        }

        if (booking.getStatus() == BookingStatus.CANCELLED) {
            throw new RuntimeException("Cannot pay cancelled booking");
        }

      
        if (paymentRepository.existsByBookingId(bookingId)) {
            throw new RuntimeException("Payment already created for this booking");
        }

        Payment payment = new Payment();
        payment.setBooking(booking);
        payment.setTotalAmount(booking.getTotalPrice());
        payment.setStatus(PaymentStatus.PENDING);

        payment.setOrderId("ORD_" + UUID.randomUUID());
        payment.setPaymentId(null);

        return paymentRepository.save(payment);
    }


    @Transactional
    public Payment markPaymentSuccess(Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (payment.getStatus() == PaymentStatus.SUCCESS) {
            throw new RuntimeException("Already successful");
        }

        payment.setStatus(PaymentStatus.SUCCESS);   
        payment.setPaymentId("PAY_" + UUID.randomUUID());

        Booking booking = payment.getBooking();
        booking.setStatus(BookingStatus.CONFIRMED);

        bookingRepository.save(booking);

        return paymentRepository.save(payment);
    }

 
    @Transactional
    public Payment markPaymentFailed(Long paymentId) {

        Payment payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setStatus(PaymentStatus.FAILED);   

        return paymentRepository.save(payment);
    }

    public Payment getPayment(Long paymentId) {
        return paymentRepository.findById(paymentId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }
}
