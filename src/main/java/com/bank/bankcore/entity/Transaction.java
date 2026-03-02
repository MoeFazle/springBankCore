package com.bank.bankcore.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "transactions")
@Data
public class Transaction {

    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING) private TransactionType type; // DEPOSIT, WITHDRAWAL, TRANSFER
    @Column(nullable=false, precision=19, scale=2)
    private BigDecimal amount;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="source_account_id", nullable=false)
    private Account sourceAccount;

    @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="target_account_id")
    private Account targetAccount; // nullable

    @Column(nullable=false, updatable=false)
    private Instant createdAt = Instant.now();

}
