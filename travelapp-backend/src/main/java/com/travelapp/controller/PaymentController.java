package com.travelapp.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import com.travelapp.entity.Payment;
import com.travelapp.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/create/{bookingId}")
    public ResponseEntity<Payment> createPayment(
            @PathVariable Long bookingId,
            Authentication authentication) {

        String email = authentication.getName(); 

        Payment payment = paymentService.createPayment(bookingId, email);

        return ResponseEntity.ok(payment);
    }

    @PostMapping("/success/{paymentId}")
    public ResponseEntity<Payment> success(
            @PathVariable Long paymentId) {

        return ResponseEntity.ok(
                paymentService.markPaymentSuccess(paymentId)
        );
    }

    @PostMapping("/failed/{paymentId}")
    public ResponseEntity<Payment> failed(
            @PathVariable Long paymentId) {

        return ResponseEntity.ok(
                paymentService.markPaymentFailed(paymentId)
        );
    }

    @GetMapping("/{paymentId}")
    public ResponseEntity<Payment> getPayment(
            @PathVariable Long paymentId) {

        return ResponseEntity.ok(
                paymentService.getPayment(paymentId)
        );
    }
}
