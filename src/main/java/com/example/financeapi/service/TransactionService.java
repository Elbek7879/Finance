package com.example.financeapi.service;

import com.example.financeapi.dto.TransactionRequestDto;
import com.example.financeapi.dto.TransactionResponseDto;
import com.example.financeapi.entity.Transaction;
import com.example.financeapi.entity.TransactionType;
import com.example.financeapi.entity.User;
import com.example.financeapi.exception.InsufficientBalanceException;
import com.example.financeapi.repository.TransactionRepository;
import com.example.financeapi.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final UserRepository userRepository;
    private final UserService userService;

    @Transactional
    public TransactionResponseDto createTransaction(TransactionRequestDto dto) {
        User user = userService.findUserOrThrow(dto.getUserId());

        applyBalanceChange(user, dto.getType(), dto.getAmount());
        userRepository.save(user);

        Transaction transaction = Transaction.builder()
                .user(user)
                .amount(dto.getAmount())
                .type(dto.getType())
                .description(dto.getDescription())
                .build();

        Transaction saved = transactionRepository.save(transaction);
        return toResponseDto(saved);
    }

    @Transactional(readOnly = true)
    public List<TransactionResponseDto> getAllTransactions() {
        return transactionRepository.findAll().stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TransactionResponseDto> getTransactionsByUser(Long userId) {
        userService.findUserOrThrow(userId); // foydalanuvchi mavjudligini tekshirish
        return transactionRepository.findByUserId(userId).stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TransactionResponseDto> getTransactionsByDateRange(
            LocalDateTime from, LocalDateTime to) {
        return transactionRepository.findByCreatedAtBetween(from, to).stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<TransactionResponseDto> getTransactionsByUserAndDateRange(
            Long userId, LocalDateTime from, LocalDateTime to) {
        userService.findUserOrThrow(userId);
        return transactionRepository.findByUserIdAndCreatedAtBetween(userId, from, to).stream()
                .map(this::toResponseDto)
                .collect(Collectors.toList());
    }

    private void applyBalanceChange(User user, TransactionType type, BigDecimal amount) {
        if (type == TransactionType.DEPOSIT) {
            user.setBalance(user.getBalance().add(amount));
        } else if (type == TransactionType.WITHDRAWAL) {
            if (user.getBalance().compareTo(amount) < 0) {
                throw new InsufficientBalanceException(user.getId(), user.getBalance(), amount);
            }
            user.setBalance(user.getBalance().subtract(amount));
        }
    }

    private TransactionResponseDto toResponseDto(Transaction transaction) {
        return TransactionResponseDto.builder()
                .id(transaction.getId())
                .userId(transaction.getUser().getId())
                .userFullName(transaction.getUser().getFullName())
                .amount(transaction.getAmount())
                .type(transaction.getType())
                .description(transaction.getDescription())
                .createdAt(transaction.getCreatedAt())
                .build();
    }
}