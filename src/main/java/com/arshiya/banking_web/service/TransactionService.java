
package com.arshiya.banking_web.service;

import com.arshiya.banking_web.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public TransactionService(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    public List<Map<String, Object>> getTransactions(long accountNumber) {

        if (!transactionRepository.accountExists(accountNumber)) {
            throw new IllegalArgumentException("Account not found.");
        }

        return transactionRepository.getTransactions(accountNumber);
    }
}
