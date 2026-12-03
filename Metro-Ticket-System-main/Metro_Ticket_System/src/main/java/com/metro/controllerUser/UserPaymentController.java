package com.metro.controllerUser;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.metro.entity.Payment;
import com.metro.service.PaymentService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/user/payments")
@RequiredArgsConstructor
public class UserPaymentController {

    private final PaymentService paymentService;

    @PostMapping("/{bookingId}")
    public ResponseEntity<Payment> makePayment(@PathVariable Integer bookingId) {
        return ResponseEntity.ok(paymentService.makePayment(bookingId));
    }
}
