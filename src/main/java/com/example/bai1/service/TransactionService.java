package com.example.bai1.service;

import org.springframework.stereotype.Service;

@Service
public class TransactionService {
    public void processPayment(String accountNumber, double amount) {
        System.out.printf("Đang xử lý thanh toán cho tài khoản %s vơi số tiền %.2f\n", accountNumber, amount);
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
