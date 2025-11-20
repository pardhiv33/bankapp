package com.demo.bankapp.controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.bankapp.bankapp.entity.Account;
import com.demo.bankapp.service.AccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/account")
public class AccountController {
	
	@Autowired
	Map<String ,AccountService> service;
	
	@Value("${serviceName}")
	private String serviceName;
	
	
	//create the account
	@PostMapping("/create")
	public  ResponseEntity<Account> createAccount(@Valid  @RequestBody Account account ) {
		Account createAccount = service.get(serviceName).createAccount(account);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(createAccount);
		
	}
	
	@GetMapping("/{accountNumber}")
	public Account getAccountByAccountNumber(@PathVariable  Long accountNumber) {
		Account account= service.get(serviceName).getAccountDetailsByAccountNumber(accountNumber); 
		return account;
		
	}
	@GetMapping("/getallaccounts")
	public List<Account> getAllAccountDetails(){
		List<Account>allAccountDetails = service.get(serviceName).getAllAccountDetails();
		return allAccountDetails;
	} 
	
	@PutMapping("/deposit/{accountNumber}/{amount}")
	public Account depositAccount(@PathVariable Long accountNumber,@PathVariable Double amount) {
		Account account = service.get(serviceName).depositAmount(accountNumber, amount);
		return account;
	}
	@PutMapping("/withdraw/{accountNumber}/{amount}")
	public Account withdrawAccount(@PathVariable Long accountNumber,@PathVariable Double amount) {
		Account account = service.get(serviceName).withdrawAmount(accountNumber, amount);
		return account;
	}
	
	@DeleteMapping("/delete/{accountNumber}") 
	public ResponseEntity<String> deleteAccount(@PathVariable Long accountNumber){
		service.get(serviceName).closeAccount(accountNumber);
		//return ResponseEntity.status(HttpStatus.ACCEPTED).body("Account closed");
		return ResponseEntity.ok("Account closed");
	}
	

}
//@PathVariable is used to extract values from the URL path in a Spring Boot controller.
