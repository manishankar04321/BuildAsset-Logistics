
package com.buildasset.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.buildasset.dto.PaymentRequest;
import com.buildasset.entity.Payment;
import com.buildasset.repository.PaymentRepository;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public Payment createPayment(PaymentRequest request) {

        Payment payment = new Payment();

        payment.setRentalId(request.getRentalId());
        payment.setContractorId(request.getContractorId());
        payment.setAmount(request.getAmount());
        payment.setPaymentMethod(request.getPaymentMethod());

        // Simulated payment processing
        payment.setStatus("SUCCESS");

        return repository.save(payment);
    }

    public List<Payment> getAllPayments() {
        return repository.findAll();
    }

    public Payment getPaymentById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Payment not found with ID: " + id));
    }

    public Payment updatePayment(Long id, PaymentRequest request) {

        Payment existing = getPaymentById(id);

        existing.setRentalId(request.getRentalId());
        existing.setContractorId(request.getContractorId());
        existing.setAmount(request.getAmount());
        existing.setPaymentMethod(request.getPaymentMethod());

        return repository.save(existing);
    }

    public Payment updatePaymentStatus(Long id, String status) {

        Payment payment = getPaymentById(id);

        if (!status.equals("SUCCESS")
                && !status.equals("FAILED")
                && !status.equals("PENDING")) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Invalid payment status");
        }

        payment.setStatus(status);

        return repository.save(payment);
    }

    public void deletePayment(Long id) {

        Payment payment = getPaymentById(id);

        repository.delete(payment);
    }
}
