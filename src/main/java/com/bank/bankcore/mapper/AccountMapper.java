package com.bank.bankcore.mapper;

import com.bank.bankcore.dto.AccountRequest;
import com.bank.bankcore.dto.AccountResponse;
import com.bank.bankcore.entity.Account;
import com.bank.bankcore.entity.Customer;

// AccountMapper.java
public final class AccountMapper {
    public static Account toEntity(AccountRequest req, Customer customer) {
        Account a = new Account();
        a.setAccountNumber(req.getAccountNumber());
        a.setAccountType(req.getAccountType());
        a.setCustomer(customer);
        return a;
    }

    public static AccountResponse toDto(Account a) {
        AccountResponse d = new AccountResponse();
        d.setId(a.getId());
        d.setAccountNumber(a.getAccountNumber());
        d.setAccountType(a.getAccountType());
        d.setBalance(a.getBalance());
        d.setCustomerId(a.getCustomer().getId());
        d.setCreatedAt(a.getCreatedAt());
        return d;
    }
}
