package com.bank.bankcore.dto;

import com.bank.bankcore.entity.TransactionType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;
import java.util.UUID;

// TransactionRequest.java
@Data
public class TransactionRequest {
    @NotNull
    private TransactionType type; // DEPOSIT, WITHDRAWAL, TRANSFER

    @NotNull
    @DecimalMin("0.01")
    private BigDecimal amount;

    @NotNull
    private UUID sourceAccountId;

    private UUID targetAccountId; // optional for DEPOSIT/WITHDRAWAL
}