package com.bank.bankcore.dto;

import com.bank.bankcore.entity.AccountType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.UUID;

@Data
public class AccountRequest {
    @NotBlank
    private String accountNumber;
    @NotNull
    private AccountType accountType;
    @NotNull
    private UUID cusottmerId;
}
