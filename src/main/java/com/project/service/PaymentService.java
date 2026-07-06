package com.project.service;

import com.project.model.Payment;
import com.project.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository) {
        this.paymentRepository = paymentRepository;
    }

    // Saves a new payment.
    public Payment savePayment(Payment payment) {
        return paymentRepository.save(payment);
    }

    // Returns all payments.
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // Returns a payment by its ID.
    public Optional<Payment> getPaymentById(Long id) {
        return paymentRepository.findById(id);
    }

    // Updates an existing payment.
    public Payment updatePayment(Long id, Payment updatedPayment) {

        Payment payment = paymentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        payment.setAmount(updatedPayment.getAmount());
        payment.setPaymentMethod(updatedPayment.getPaymentMethod());
        payment.setPaymentStatus(updatedPayment.getPaymentStatus());
        payment.setBooking(updatedPayment.getBooking());

        return paymentRepository.save(payment);
    }

    // Deletes a payment by its ID.
    public void deletePayment(Long id) {
        paymentRepository.deleteById(id);
    }
}