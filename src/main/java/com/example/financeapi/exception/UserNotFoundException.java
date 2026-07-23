package com.example.financeapi.exception;

public class UserNotFoundException extends RuntimeException {

    public UserNotFoundException(Long id) {
        super("Foydalanuvchi topilmadi, ID: " + id);
    }

    public UserNotFoundException(String message) {
        super(message);
    }
}