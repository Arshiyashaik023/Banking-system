
package com.arshiya.banking_web.model;

import java.math.BigDecimal;

public class TransferRequest {

    private long receiverAccountNumber;
    private BigDecimal amount;

    public long getReceiverAccountNumber() {
        return receiverAccountNumber;
    }

    public void setReceiverAccountNumber(long receiverAccountNumber) {
        this.receiverAccountNumber = receiverAccountNumber;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
