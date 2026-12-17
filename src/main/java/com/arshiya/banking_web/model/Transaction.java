
package com.arshiya.banking_web.model;

import java.math.BigDecimal;

public class Transaction {

    private int transactionId;
    private int accountId;
    private BigDecimal amount;

    // Default constructor
    public Transaction() {
    }

    // Constructor with values
    public Transaction(int transactionId, int accountId,
                       BigDecimal amount) {

        this.transactionId = transactionId;
        this.accountId = accountId;
        this.amount = amount;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(int transactionId) {
        this.transactionId = transactionId;
    }

    public int getAccountId() {
        return accountId;
    }

    public void setAccountId(int accountId) {
        this.accountId = accountId;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
