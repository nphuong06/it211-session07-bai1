package com.example.bai1.controller;

import com.example.bai1.service.TransactionService;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@AllArgsConstructor
public class TransactionController {
    private TransactionService transactionService;

    @GetMapping
    public String processPayment() {
        transactionService.processPayment("123456789", 1000.0);
        return "Payment processed successfully";
    }
}
