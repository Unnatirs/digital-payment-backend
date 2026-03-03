package com.payment.service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.payment.exception.AccountNotFoundException;
import com.payment.exception.InsufficientBalanceException;
import com.payment.model.Account;
import com.payment.model.Transaction;
import com.payment.repository.AccountRepository;
import com.payment.repository.TransactionRepository;

import jakarta.transaction.Transactional;

@Service
public class TransactionService {
	@Autowired
    private AccountRepository accountRepository;

    @Autowired
    private TransactionRepository transactionRepository;

    @Transactional
    public String transferMoney(String fromAcc, String toAcc, BigDecimal amount) {

    	Account sender = accountRepository.findByAccountNumber(fromAcc)
                .orElseThrow(() -> new AccountNotFoundException("Sender account not found"));

        Account receiver = accountRepository.findByAccountNumber(toAcc)
                .orElseThrow(() -> new AccountNotFoundException("Reciever account not found"));

        if (sender.getBalance().compareTo(amount) < 0) {
        	throw new InsufficientBalanceException("Insufficient balance");
        }

        sender.setBalance(sender.getBalance().subtract(amount));
        receiver.setBalance(receiver.getBalance().add(amount));

        accountRepository.save(sender);
        accountRepository.save(receiver);

        Transaction txn = new Transaction();
        try {
        	   // transfer logic
        	txn.setFromAccount(fromAcc);
            txn.setToAccount(toAcc);
            txn.setAmount(amount);
            txn.setStatus("SUCCESS");
            txn.setTransactionTime(LocalDateTime.now());

            transactionRepository.save(txn);

            return "Transfer Successful";
        	   
        	} catch (Exception e) {
        	   txn.setStatus("FAILED");
        	   return "Transfer UnSuccessful";
        	}
        
    }
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }
    public Page<Transaction> getTransactions(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);

        return transactionRepository.findAll(pageable);
    }
    public Map<String, Object> getReport() {

        long total = transactionRepository.count();
        long success = transactionRepository.countByStatus("SUCCESS");
        long failed = transactionRepository.countByStatus("FAILED");

        Double totalAmount = transactionRepository.getTotalTransferredAmount();
        if (totalAmount == null) {
            totalAmount = 0.0;
        }

        Map<String, Object> report = new HashMap<>();
        report.put("totalTransactions", total);
        report.put("successfulTransactions", success);
        report.put("failedTransactions", failed);
        report.put("totalTransferredAmount", totalAmount);

        return report;
    }
}
