
package com.arshiya.banking_web.controller;

import com.arshiya.banking_web.service.TransactionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/accounts")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/{accountNumber}/transactions")
    public ResponseEntity<?> getTransactions(
            @PathVariable long accountNumber) {

        try {
            List<Map<String, Object>> transactions =
                    transactionService.getTransactions(accountNumber);

            return ResponseEntity.ok(transactions);

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
