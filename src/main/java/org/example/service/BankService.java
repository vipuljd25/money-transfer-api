
package org.example.service;

import org.example.model.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BankService {

    private final Map<String, BigDecimal> balances = new ConcurrentHashMap<>();

    public Account createAccount(CreateAccountRequest req) {
        balances.put(req.getId(), req.getInitialBalance());
        return new Account(req.getId(), req.getInitialBalance());
    }

    public Map<String, Account> getAccounts() {
        return balances.entrySet().stream()
                .collect(java.util.stream.Collectors.toMap(
                        Map.Entry::getKey,
                        e -> new Account(e.getKey(), e.getValue())
                ));
    }

    public synchronized TransferResult transfer(TransferRequest req) {
        BigDecimal fromBal = balances.get(req.getFromAccountId());
        BigDecimal toBal = balances.get(req.getToAccountId());

        if (fromBal == null || toBal == null) {
            throw new RuntimeException("Account not found");
        }

        if (fromBal.compareTo(req.getAmount()) < 0) {
            throw new RuntimeException("Insufficient funds");
        }

        BigDecimal newFrom = fromBal.subtract(req.getAmount());
        BigDecimal newTo = toBal.add(req.getAmount());

        balances.put(req.getFromAccountId(), newFrom);
        balances.put(req.getToAccountId(), newTo);

        return new TransferResult(
                new Account(req.getFromAccountId(), newFrom),
                new Account(req.getToAccountId(), newTo),
                req.getAmount()
        );
    }
}
