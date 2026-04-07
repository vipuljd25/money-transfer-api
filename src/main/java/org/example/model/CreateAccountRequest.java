
package org.example.model;

import java.math.BigDecimal;

public class CreateAccountRequest {
    private String id;
    private BigDecimal initialBalance;

    public String getId() { return id; }
    public BigDecimal getInitialBalance() { return initialBalance; }
}
