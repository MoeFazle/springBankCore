package com.bank.bankcore.mapper;

import com.bank.bankcore.dto.TransactionRequest;
import com.bank.bankcore.dto.TransactionResponse;
import com.bank.bankcore.entity.Account;
import com.bank.bankcore.entity.Transaction;

// TransactionMapper.java
public final class TransactionMapper {
    public static Transaction toEntity(TransactionRequest req, Account source, Account target) {
        Transaction t = new Transaction();
        t.setType(req.getType());
        t.setAmount(req.getAmount());
        t.setSourceAccount(source);
        t.setTargetAccount(target);
        return t;
    }

    public static TransactionResponse toDto(Transaction t) {
        TransactionResponse d = new TransactionResponse();
        d.setId(t.getId());
        d.setType(t.getType());
        d.setAmount(t.getAmount());
        d.setSourceAccountId(t.getSourceAccount().getId());
        d.setTargetAccountId(t.getTargetAccount() != null ? t.getTargetAccount().getId() : null);
        d.setCreatedAt(t.getCreatedAt());
        return d;
    }
}
