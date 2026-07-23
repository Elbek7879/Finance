package com.example.financeapi.exception;

public class EmailAlreadyExistsException extends RuntimeException {

    public EmailAlreadyExistsException(String email) {
        super("Bunday email allaqachon ro'yxatdan o'tgan: " + email);
    }
}