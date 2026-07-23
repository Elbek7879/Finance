package com.example.financeapi.dto;

import com.example.financeapi.entity.TransactionType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransactionRequestDto {

    @NotNull(message = "Foydalanuvchi ID si kiritilishi shart")
    private Long userId;

    @NotNull(message = "Summa kiritilishi shart")
    @DecimalMin(value = "0.01", message = "Summa 0 dan katta bo'lishi kerak")
    private BigDecimal amount;

    @NotNull(message = "Tranzaksiya turi kiritilishi shart")
    private TransactionType type;

    private String description;
}