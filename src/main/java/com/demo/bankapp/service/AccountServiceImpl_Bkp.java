package com.demo.bankapp.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.demo.bankapp.bankapp.entity.Account;
import com.demo.bankapp.bankapp.entity.AccountServiceDetails;
import com.demo.bankapp.repo.AccountRepository;
import com.demo.bankapp.repo.AccountServiceDetailsRepository;

@Service("accountService_Backup")
public class AccountServiceImpl_Bkp implements AccountService {

    @Autowired
    private AccountRepository repo;

    @Autowired
    private AccountServiceDetailsRepository serviceDetailsRepo;

    // === Personal Account Config ===
    @Value("${personal.service.name}")
    private String personalServiceName;

    @Value("${personal.service.code}")
    private Long personalServiceCode;

    @Value("${personal.service.minimumBalance}")
    private double personalServiceMinimumBalance;

    // === Savings Account Config ===
    @Value("${savings.service.name}")
    private String savingsServiceName;

    @Value("${savings.service.code}")
    private Long savingsServiceCode;

    @Value("${savings.service.minimumBalance}")
    private double savingsServiceMinimumBalance;

    // === Fixed Account Config ===
    @Value("${fixed.service.name}")
    private String fixedServiceName;

    @Value("${fixed.service.code}")
    private Long fixedServiceCode;

    @Value("${fixed.service.minimumBalance}")
    private double fixedServiceMinimumBalance;

    // ===== CREATE ACCOUNT =====
    @Override
    public Account createAccount(Account account) {
        Account savedAccount = repo.save(account);
        String type = account.getAccountType().toLowerCase();

        AccountServiceDetails serviceDetails = new AccountServiceDetails();

        switch (type) {
            case "personal":
                serviceDetails.setServiceCode(personalServiceCode);
                serviceDetails.setServiceName(personalServiceName);
                serviceDetails.setMinimumBal(personalServiceMinimumBalance);
                break;

            case "savings":
                serviceDetails.setServiceCode(savingsServiceCode);
                serviceDetails.setServiceName(savingsServiceName);
                serviceDetails.setMinimumBal(savingsServiceMinimumBalance);
                break;

            case "fixed":
                serviceDetails.setServiceCode(fixedServiceCode);
                serviceDetails.setServiceName(fixedServiceName);
                serviceDetails.setMinimumBal(fixedServiceMinimumBalance);
                break;

            default:
                throw new IllegalArgumentException("Invalid account type: " + type);
        }

        serviceDetails.setAccountType(type);
        serviceDetailsRepo.save(serviceDetails);

        return savedAccount;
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
