package com.example.financeapi.repository;

import com.example.financeapi.entity.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByUserId(Long userId);

    List<Transaction> findByCreatedAtBetween(LocalDateTime from, LocalDateTime to);

    List<Transaction> findByUserIdAndCreatedAtBetween(Long userId, LocalDateTime from, LocalDateTime to);
}