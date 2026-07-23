package com.example.financeapi.controller;

import com.example.financeapi.dto.TransactionRequestDto;
import com.example.financeapi.dto.TransactionResponseDto;
import com.example.financeapi.service.TransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    @PostMapping
    public ResponseEntity<TransactionResponseDto> createTransaction(
            @Valid @RequestBody TransactionRequestDto dto) {
        TransactionResponseDto created = transactionService.createTransaction(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    /**
     * Barcha filtrlarni bitta endpointda birlashtiradi:
     * GET /api/transactions                              -> barcha tranzaksiyalar
     * GET /api/transactions?userId=1                      -> foydalanuvchi bo'yicha
     * GET /api/transactions?from=...&to=...                -> sana oralig'i bo'yicha
     * GET /api/transactions?userId=1&from=...&to=...       -> ikkalasi bo'yicha
     */
    @GetMapping
    public ResponseEntity<List<TransactionResponseDto>> getTransactions(
            @RequestParam(required = false) Long userId,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime from,
            @RequestParam(required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime to) {

        List<TransactionResponseDto> result;

        if (userId != null && from != null && to != null) {
            result = transactionService.getTransactionsByUserAndDateRange(userId, from, to);
        } else if (userId != null) {
            result = transactionService.getTransactionsByUser(userId);
        } else if (from != null && to != null) {
            result = transactionService.getTransactionsByDateRange(from, to);
        } else {
            result = transactionService.getAllTransactions();
        }

        return ResponseEntity.ok(result);
    }
}