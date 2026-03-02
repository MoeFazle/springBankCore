package com.bank.bankcore.mapper;

import com.bank.bankcore.dto.CustomerRequest;
import com.bank.bankcore.dto.CustomerResponse;
import com.bank.bankcore.entity.Customer;


// CustomerMapper.java
public final class CustomerMapper {

    // Convert CustomerRequest → Customer entity
    public static Customer toEntity(CustomerRequest req
    //        , PasswordEncoder passwordEncoder
    ) {
        Customer c = new Customer();
        c.setFirstName(req.getFirstName());
        c.setLastName(req.getLastName());
        c.setEmail(req.getEmail());
        //c.setPassword(passwordEncoder.encode(req.getPassword())); // hash password
        return c;
    }

    // Convert Customer entity → CustomerResponse
    public static CustomerResponse toDto(Customer c) {
        CustomerResponse d = new CustomerResponse();
        d.setId(c.getId());
        d.setFirstName(c.getFirstName());
        d.setLastName(c.getLastName());
        d.setEmail(c.getEmail());
       // d.setCreatedAt(c.getCreatedAt());
        return d;
    }
}
