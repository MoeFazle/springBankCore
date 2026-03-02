package com.bank.bankcore.dto;

import lombok.Data;

import java.time.Instant;
import java.util.UUID;

// CustomerResponse.java
@Data
public class CustomerResponse {
    private UUID id;
    private String firstName;
    private String lastName;
    private String email;
    private Instant createdAt;
}
