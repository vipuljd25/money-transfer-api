
package org.example.model;

import java.math.BigDecimal;

public class TransferRequest {
    private String fromAccountId;
    private String toAccountId;
    private BigDecimal amount;

    public String getFromAccountId() { return fromAccountId; }
    public String getToAccountId() { return toAccountId; }
    public BigDecimal getAmount() { return amount; }
}
