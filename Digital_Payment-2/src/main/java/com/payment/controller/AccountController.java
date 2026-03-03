package com.payment.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payment.dto.AccountRequestDTO;
import com.payment.model.Account;
import com.payment.service.AccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/accounts")
public class AccountController {
	 @Autowired
	    private AccountService accountService;

	 @PostMapping
	 public ResponseEntity<Account> createAccount(@Valid @RequestBody AccountRequestDTO dto) {

	     Account account = new Account();
	     account.setAccountNumber(dto.getAccountNumber());
	     account.setAccountHolderName(dto.getAccountHolderName());
	     account.setBalance(dto.getBalance());

	     Account savedAccount = accountService.createAccount(account);

	     return ResponseEntity.ok(savedAccount);
	 }

	    @GetMapping("/{accountNumber}")
	    public Account getAccount(@PathVariable String accountNumber) {
	        return accountService.getAccount(accountNumber);
	    }
}
