
package com.arshiya.banking_web.model;

import java.math.BigDecimal;

public class Account {

    private int accountId;
    private int customerId;
    private long accountNumber;
    private BigDecimal balance;

    // Default constructor
    public Account() {
    }

    // Constructor with values
    public Account(int accountId, int customerId,
                   long accountNumber, BigDecimal balance) {

        this.accountId = accountId;
        this.customerId = customerId;
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public long getAccountNumber() {
        return accountNumber;
    }

    public void setAccountNumber(long accountNumber) {
        this.accountNumber = accountNumber;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }
}
