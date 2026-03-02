package com.bank.bankcore.dto;

import com.bank.bankcore.entity.TransactionType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

// TransactionResponse.java
@Data
public class TransactionResponse {
    private UUID id;
    private TransactionType type;
    private BigDecimal amount;
    private UUID sourceAccountId;
    private UUID targetAccountId; // nullable
    private Instant createdAt;
}
