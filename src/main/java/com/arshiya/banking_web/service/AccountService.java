
package com.arshiya.banking_web.service;

import com.arshiya.banking_web.model.Account;
import com.arshiya.banking_web.repository.AccountRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.arshiya.banking_web.model.TransferRequest;

import java.math.BigDecimal;
import java.util.Optional;

@Service
public class AccountService {

    private final AccountRepository accountRepository;

    public AccountService(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    // Fetch account details
    public Optional<Account> getAccountByNumber(long accountNumber) {
        return accountRepository.findByAccountNumber(accountNumber);
    }

    // Deposit money
    @Transactional
    public Account deposit(long accountNumber, BigDecimal amount) {

        // Check whether amount is valid
        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new IllegalArgumentException(
                    "Deposit amount must be greater than zero"
            );
        }

        // Check whether account exists
        Account account = accountRepository
                .findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new IllegalArgumentException("Account not found")
                );

        // Update account balance
        int updatedRows = accountRepository.depositBalance(
                accountNumber, amount
        );

        if (updatedRows != 1) {
            throw new IllegalStateException("Could not update balance");
        }

        // Save deposit transaction
        int savedRows = accountRepository.saveDepositTransaction(
                accountNumber, amount
        );

        if (savedRows != 1) {
            throw new IllegalStateException(
                    "Could not save deposit transaction"
            );
        }

        // Return updated account details
        return accountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() ->
                        new IllegalStateException("Account not found")
                );
    }

@Transactional
public Account withdraw(long accountNumber, BigDecimal amount) {

    if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
        throw new IllegalArgumentException("Amount must be greater than zero");
    }

    Account account = getAccountByNumber(accountNumber)
            .orElseThrow(() -> new IllegalArgumentException("Account not found"));

    if (account.getBalance().compareTo(amount) < 0) {
        throw new IllegalArgumentException("Insufficient balance");
    }

    int updatedRows = accountRepository.withdrawBalance(accountNumber, amount);

    if (updatedRows != 1) {
        throw new IllegalStateException("Withdrawal failed");
    }

    int transactionRows = accountRepository.saveWithdrawTransaction(accountNumber, amount);

    if (transactionRows != 1) {
        throw new IllegalStateException("Transaction recording failed");
    }

    return getAccountByNumber(accountNumber)
            .orElseThrow(() -> new IllegalStateException("Account not found"));
}

@Transactional
public Account transfer(long senderAccountNumber, TransferRequest request) {

    long receiverAccountNumber = request.getReceiverAccountNumber();
    BigDecimal amount = request.getAmount();

    // 1. Validate the amount
    if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
        throw new IllegalArgumentException("Enter a valid transfer amount.");
    }

    // 2. Prevent transferring to the same account
    if (senderAccountNumber == receiverAccountNumber) {
        throw new IllegalArgumentException(
                "You cannot transfer money to the same account.");
    }

    // 3. Check whether sender account exists
    Account sender = accountRepository
            .findByAccountNumber(senderAccountNumber)
            .orElseThrow(() ->
                    new IllegalArgumentException("Sender account not found."));

    // 4. Check whether receiver account exists
    accountRepository.findByAccountNumber(receiverAccountNumber)
            .orElseThrow(() ->
                    new IllegalArgumentException("Receiver account not found."));

    // 5. Check sender balance
    if (sender.getBalance().compareTo(amount) < 0) {
        throw new IllegalArgumentException("Insufficient balance.");
    }

    // 6. Deduct money from sender
    int debitResult = accountRepository.transferOut(
            senderAccountNumber, amount);

    if (debitResult != 1) {
        throw new IllegalStateException("Unable to debit sender account.");
    }

    // 7. Add money to receiver
    int creditResult = accountRepository.transferIn(
            receiverAccountNumber, amount);

    if (creditResult != 1) {
        throw new IllegalStateException("Unable to credit receiver account.");
    }

    // 8. Save sender transaction
    int senderTransaction = accountRepository.saveTransferTransaction(
            senderAccountNumber,
            amount,
            "TRANSFER_OUT",
            "Money transferred to account " + receiverAccountNumber
    );

    // 9. Save receiver transaction
    int receiverTransaction = accountRepository.saveTransferTransaction(
            receiverAccountNumber,
            amount,
            "TRANSFER_IN",
            "Money received from account " + senderAccountNumber
    );

    if (senderTransaction != 1 || receiverTransaction != 1) {
        throw new IllegalStateException("Unable to save transfer transactions.");
    }

    // 10. Return updated sender account
    return accountRepository.findByAccountNumber(senderAccountNumber)
            .orElseThrow(() ->
                    new IllegalStateException("Unable to fetch updated account."));
}


public Account login(long accountNumber, String pin) {

    if (pin == null || !pin.matches("\\d{4,6}")) {
        throw new IllegalArgumentException(
                "Enter a valid 4 to 6 digit PIN."
        );
    }

    Account account = accountRepository
            .findByAccountNumber(accountNumber)
            .orElseThrow(() ->
                    new IllegalArgumentException(
                            "Invalid account number or PIN."
                    )
            );

    boolean validPin = accountRepository.verifyPin(
            accountNumber,
            Integer.parseInt(pin)
    );

    if (!validPin) {
        throw new IllegalArgumentException(
                "Invalid account number or PIN."
        );
    }

    return account;
}

}
