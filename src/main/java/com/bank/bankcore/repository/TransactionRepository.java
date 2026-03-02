package com.bank.bankcore.repository;

import com.bank.bankcore.entity.Transaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface TransactionRepository extends JpaRepository<Transaction, UUID> {
    Page<Transaction> findBySourceAccountIdOrTargetAccountId(UUID s, UUID t, Pageable p);
}
