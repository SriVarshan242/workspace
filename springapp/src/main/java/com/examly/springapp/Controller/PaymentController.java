package com.examly.springapp.Controller;

import com.examly.springapp.Model.*;
import com.examly.springapp.Service.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping
    public ResponseEntity<Payment> create(@RequestBody Payment payment) {
        return ResponseEntity.ok(paymentService.createPayment(payment));
    }

    @GetMapping
    public ResponseEntity<List<Payment>> getAll() {
        return ResponseEntity.ok(paymentService.getAllPayments());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        Optional<Payment> optional = paymentService.getPaymentById(id);
        return optional.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody Payment updated) {
        Optional<Payment> optional = paymentService.getPaymentById(id);
        if (optional.isEmpty()) return ResponseEntity.notFound().build();

        Payment existing = optional.get();
        existing.setUser(updated.getUser());
        existing.setClassObj(updated.getClassObj());
        existing.setPaymentAmount(updated.getPaymentAmount());
        existing.setPaymentDate(updated.getPaymentDate());
        existing.setPaymentStatus(updated.getPaymentStatus());
        existing.setPaymentMethod(updated.getPaymentMethod());

        return ResponseEntity.ok(paymentService.updatePayment(existing));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        paymentService.deletePayment(id);
        return ResponseEntity.ok("Payment deleted successfully.");
    }
}
