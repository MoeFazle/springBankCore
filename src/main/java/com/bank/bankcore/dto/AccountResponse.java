package com.bank.bankcore.dto;

import com.bank.bankcore.entity.AccountType;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

// AccountResponse.java
@Data
public class AccountResponse {
    private UUID id;
    private String accountNumber;
    private AccountType accountType;
    private BigDecimal balance;
    private UUID customerId;
    private Instant createdAt;
}
