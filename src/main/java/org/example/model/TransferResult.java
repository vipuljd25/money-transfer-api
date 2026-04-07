
package org.example.model;

import java.math.BigDecimal;

public class TransferResult {
    private Account fromAccount;
    private Account toAccount;
    private BigDecimal transferredAmount;

    public TransferResult(Account fromAccount, Account toAccount, BigDecimal transferredAmount) {
        this.fromAccount = fromAccount;
        this.toAccount = toAccount;
        this.transferredAmount = transferredAmount;
    }

    public Account getFromAccount() { return fromAccount; }
    public Account getToAccount() { return toAccount; }
    public BigDecimal getTransferredAmount() { return transferredAmount; }
}
