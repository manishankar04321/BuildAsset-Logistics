
package com.buildasset.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.buildasset.dto.PaymentRequest;
import com.buildasset.entity.Payment;
import com.buildasset.service.PaymentService;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Payment> createPayment(
            @Valid @RequestBody PaymentRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(service.createPayment(request));
    }

    @GetMapping
    public ResponseEntity<List<Payment>> getAllPayments() {
        return ResponseEntity.ok(service.getAllPayments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Payment> getPaymentById(
            @PathVariable("id") Long id) {

        return ResponseEntity.ok(service.getPaymentById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Payment> updatePayment(
            @PathVariable("id") Long id,
            @Valid @RequestBody PaymentRequest request) {

        return ResponseEntity.ok(service.updatePayment(id, request));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<Payment> updatePaymentStatus(
            @PathVariable("id") Long id,
            @RequestParam String status) {

        return ResponseEntity.ok(
                service.updatePaymentStatus(id, status.toUpperCase()));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePayment(
            @PathVariable("id") Long id) {

        service.deletePayment(id);

        return ResponseEntity.ok("Payment deleted successfully");
    }
}
