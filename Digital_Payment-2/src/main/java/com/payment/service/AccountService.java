package com.payment.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.payment.exception.AccountNotFoundException;
import com.payment.model.Account;
import com.payment.repository.AccountRepository;

@Service
public class AccountService {
	 @Autowired
	    private AccountRepository accountRepository;

	    public Account createAccount(Account account) {
	        return accountRepository.save(account);
	    }

	    public Account getAccount(String accountNumber) {
	        return accountRepository.findByAccountNumber(accountNumber)
	                .orElseThrow(() -> new AccountNotFoundException("Sender account not found"));
	    }
}
