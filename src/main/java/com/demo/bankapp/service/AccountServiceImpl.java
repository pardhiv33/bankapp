
package com.demo.bankapp.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.demo.bankapp.bankapp.entity.Account;
import com.demo.bankapp.bankapp.entity.AccountServiceDetails;
import com.demo.bankapp.repo.AccountRepository;
import com.demo.bankapp.repo.AccountServiceDetailsRepository;

@Service("accountService")
public class AccountServiceImpl implements AccountService {

    @Autowired
    private AccountRepository repo;

    @Autowired
    private AccountServiceDetailsRepository serviceDetailsRepo;
   
    @Autowired
    private Environment environment;

  
    // ===== CREATE ACCOUNT =====
    @Override
    @Transactional
    public Account createAccount(Account account) {
       try {
        String type = account.getAccountType().toLowerCase();

        AccountServiceDetails serviceDetails = new AccountServiceDetails();
        

        switch (type) {
            case "personal":
                //serviceDetails.setServiceCode((Long.valueOf(environment.getProperty("personal.service.code"))));
                serviceDetails.setServiceName(environment.getProperty("personal.service.name"));
                serviceDetails.setMinimumBal(Double.parseDouble(environment.getProperty("personal.service.minimumBalance")));
                break;

            case "savings":
                //serviceDetails.setServiceCode((Long.valueOf(environment.getProperty("savings.service.code"))));
                serviceDetails.setServiceName(environment.getProperty("savings.service.name"));
                serviceDetails.setMinimumBal(Double.parseDouble(environment.getProperty("savings.service.minimumBalance")));
                break;

            case "fixed":
                //serviceDetails.setServiceCode((Long.valueOf(environment.getProperty("fixed.service.code"))));
                serviceDetails.setServiceName(environment.getProperty("fixed.service.name"));
                serviceDetails.setMinimumBal(Double.parseDouble(environment.getProperty("fixed.service.minimumBalance")));
                break;

            default:
                throw new IllegalArgumentException("Invalid account type: " + type);
        }

        
        Account accountEntity = new Account();
        accountEntity.setAccount_balance(account.getAccount_balance());
        accountEntity.setAccount_holder_name(account.getAccount_holder_name());
        accountEntity.setAccountType(account.getAccountType());


        AccountServiceDetails detail = new AccountServiceDetails();
        detail.setAccountType("Internet Banking");
        account.addService(serviceDetails); // sets both sides

        return repo.save(account); // cascades and saves both
        //serviceDetails.setAccount(savedAccount);  // FIXED: Attach the saved account
        //serviceDetailsRepo.save(serviceDetails);  //  Hibernate now uses the attached entity

       } catch (Exception e) {
    	   e.printStackTrace();
    	   return null;
       }
        
    }

    // ===== GET ACCOUNT BY NUMBER =====
    @Override
    public Account getAccountDetailsByAccountNumber(Long accountNumber) {
        return repo.findById(accountNumber)
                .orElseThrow(() -> new IllegalArgumentException("Account not found with number: " + accountNumber));
    }

    // ===== GET ALL ACCOUNTS =====
    @Override
    public List<Account> getAllAccountDetails() {
        return repo.findAll();
    }

    // ===== DEPOSIT =====
    @Override
    public Account depositAmount(Long accountNumber, Double amount) {
        if (amount == null || amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be greater than 0");
        }

        Account account = repo.findById(accountNumber)
                .orElseThrow(() -> new IllegalArgumentException("Account not found with number: " + accountNumber));

        System.out.println("Attempting deposit...");
        System.out.println("Account Number: " + account.getAccount_number());
        System.out.println("Account Holder: " + account.getAccount_holder_name());
        System.out.println("Account Type: " + account.getAccountType());
        System.out.println("Current Balance: " + account.getAccount_balance());
        System.out.println("Deposit Amount: " + amount);

        if (account.getAccount_holder_name() == null || account.getAccount_holder_name().isBlank()) {
            throw new IllegalStateException("Account holder name is missing");
        }

        if (account.getAccountType() == null || account.getAccountType().isBlank()) {
            throw new IllegalStateException("Account type is missing");
        }

        account.setAccount_balance(account.getAccount_balance() + amount);
        Account savedAccount = repo.save(account);

        System.out.println("Deposit successful. New balance: " + savedAccount.getAccount_balance());

        return savedAccount;
    }

    // ===== WITHDRAW =====
    @Override
    public Account withdrawAmount(Long accountNumber, Double amount) {
        if (amount == null || amount <= 0) {
            throw new IllegalArgumentException("Withdrawal amount must be greater than 0");
        }

        Account account = repo.findById(accountNumber)
                .orElseThrow(() -> new IllegalArgumentException("Account not found with number: " + accountNumber));

        double currentBalance = account.getAccount_balance();
        if (currentBalance < amount) {
            throw new IllegalArgumentException("Insufficient balance for withdrawal");
        }

        account.setAccount_balance(currentBalance - amount);
        return repo.save(account);
    }

    // ===== CLOSE ACCOUNT =====
    @Override
    public void closeAccount(Long accountNumber) {
        Account account = repo.findById(accountNumber)
                .orElseThrow(() -> new IllegalArgumentException("Account not found with number: " + accountNumber));
        repo.delete(account);
    }
}