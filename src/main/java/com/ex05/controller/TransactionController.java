package com.ex05.controller;

import com.ex05.service.TransactionService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/transactions")
public class TransactionController {
    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping("/perform")
    public String performTransaction(@RequestParam String toWallet,
                                     @RequestParam double amount) {
        return transactionService.performTransaction(toWallet, amount);
    }
}