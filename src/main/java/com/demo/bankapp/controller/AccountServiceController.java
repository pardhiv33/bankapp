package com.demo.bankapp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.demo.bankapp.bankapp.entity.Account;
import com.demo.bankapp.service.AccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/service")  // base path will be /service
public class AccountServiceController {

    @Autowired
    private AccountService accountService;

    @Value("${serviceName}")
    private String serviceName;

    // Post API to create account
    @PostMapping("/create")
    public ResponseEntity<Account> createAccount(@Valid @RequestBody Account account) {
        Account createdAccount = accountService.createAccount(account);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdAccount);
    }
}
