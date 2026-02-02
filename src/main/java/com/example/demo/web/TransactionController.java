package com.example.demo.web;

import com.example.demo.domain.*;
import com.example.demo.service.TransactionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/demo")
    public List<String> demo() {
        List<Transaction> transactions = List.of(
            new Payment("P1", new BigDecimal("1200.00"), "Amazon"),
            new Transfer("T1", new BigDecimal("6000.00"), "FR76...", "BE89..."),
            new Withdrawal("W1", new BigDecimal("100.00"), "ATM-PARIS-01")
        );

        return transactions.stream()
                .map(t -> transactionService.auditTransaction(t) + " (High Value: " + transactionService.isHighValue(t) + ")")
                .collect(Collectors.toList());
    }
}
