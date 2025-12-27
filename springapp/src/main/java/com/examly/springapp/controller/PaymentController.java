package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import com.examly.springapp.model.Payment;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    
    @GetMapping("/{id}")
    public Payment getPayment(@PathVariable Long id) {
        return new Payment();
    }
}