package com.demo.bankapp.service;

import java.util.List;

import com.demo.bankapp.bankapp.entity.Account;

public interface AccountService {
	 Account createAccount(Account account);
	 Account getAccountDetailsByAccountNumber(Long accountNumber);
	 List<Account> getAllAccountDetails();
	 Account depositAmount(Long accountNumber , Double amount);
	 Account withdrawAmount(Long accountNumber,Double amount);
	 void closeAccount(Long accountNumber);
	
 
}
