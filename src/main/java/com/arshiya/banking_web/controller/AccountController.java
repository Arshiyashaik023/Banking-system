
package com.arshiya.banking_web.controller;

import com.arshiya.banking_web.model.Account;
import com.arshiya.banking_web.model.DepositRequest;
import com.arshiya.banking_web.service.AccountService;
import com.arshiya.banking_web.model.TransferRequest;
import com.arshiya.banking_web.model.LoginRequest;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;
//import org.springframework.http.ResponseEntity;
@RestController
@RequestMapping("/api/accounts")
public class AccountController {

    private final AccountService accountService;

    public AccountController(AccountService accountService) {
        this.accountService = accountService;
    }

    // Get account details
    @GetMapping("/{accountNumber}")
    public ResponseEntity<Account> getAccount(
            @PathVariable long accountNumber) {

        Optional<Account> account =
                accountService.getAccountByNumber(accountNumber);

        return account
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Deposit money
    @PostMapping("/{accountNumber}/deposit")
    public ResponseEntity<?> deposit(
            @PathVariable long accountNumber,
            @RequestBody DepositRequest request) {

        try {
            Account updatedAccount = accountService.deposit(
                    accountNumber,
                    request.getAmount()
            );

            return ResponseEntity.ok(updatedAccount);

        } catch (IllegalArgumentException |
                 IllegalStateException e) {

            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

@PostMapping("/{accountNumber}/withdraw")
public ResponseEntity<?> withdraw(
        @PathVariable long accountNumber,
        @RequestBody DepositRequest request) {

    try {
        Account account = accountService.withdraw(
                accountNumber,
                request.getAmount()
        );

        return ResponseEntity.ok(account);

    } catch (IllegalArgumentException | IllegalStateException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}

@PostMapping("/{accountNumber}/transfer")
public ResponseEntity<?> transfer(
        @PathVariable long accountNumber,
        @RequestBody TransferRequest request) {

    try {
        Account updatedAccount =
                accountService.transfer(accountNumber, request);

        return ResponseEntity.ok(updatedAccount);

    } catch (IllegalArgumentException | IllegalStateException e) {
        return ResponseEntity.badRequest().body(e.getMessage());
    }
}

@PostMapping("/login")
public ResponseEntity<?> login(@RequestBody LoginRequest request) {

    try {
        Account account = accountService.login(
                request.getAccountNumber(),
                request.getPin()
        );

        return ResponseEntity.ok(account);

    } catch (IllegalArgumentException e) {

        return ResponseEntity
                .status(401)
                .body(e.getMessage());
    }
}

}
