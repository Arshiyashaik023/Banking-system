
package com.arshiya.banking_web.model;

import java.math.BigDecimal;

public class DepositRequest {

    private BigDecimal amount;

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }
}
