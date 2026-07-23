package com.example.financeapi.exception;

import java.math.BigDecimal;

public class InsufficientBalanceException extends RuntimeException {

    public InsufficientBalanceException(Long userId, BigDecimal balance, BigDecimal requested) {
        super(String.format(
                "Foydalanuvchi (ID: %d) balansida mablag' yetarli emas. Mavjud: %s, So'ralgan: %s",
                userId, balance, requested
        ));
    }
}