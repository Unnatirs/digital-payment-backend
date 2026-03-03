package com.payment.controller;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.payment.dto.TransferRequestDTO;
import com.payment.model.Transaction;
import com.payment.response.ApiResponse;
import com.payment.service.TransactionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService transactionService;

    @PostMapping("/transfer")
    public ResponseEntity<ApiResponse<String>> transfer(
            @Valid @RequestBody TransferRequestDTO dto) {

        String result = transactionService.transferMoney(
                dto.getFromAccount(),
                dto.getToAccount(),
                dto.getAmount()
        );

        ApiResponse<String> response =
                new ApiResponse<>("SUCCESS", result, null);

        return ResponseEntity.ok(response);
    }
    @GetMapping
    public ResponseEntity<ApiResponse<Page<Transaction>>> getTransactions(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size) {

        Page<Transaction> transactions =
                transactionService.getTransactions(page, size);

        ApiResponse<Page<Transaction>> response =
                new ApiResponse<>("SUCCESS", "Transaction list fetched", transactions);

        return ResponseEntity.ok(response);
    }
    @GetMapping("/report")
    public ResponseEntity<ApiResponse<Map<String, Object>>> getReport() {

        Map<String, Object> report = transactionService.getReport();

        ApiResponse<Map<String, Object>> response =
                new ApiResponse<>("SUCCESS", "Report generated successfully", report);

        return ResponseEntity.ok(response);
    }
}
