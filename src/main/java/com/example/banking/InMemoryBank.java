package com.example.banking;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public final class InMemoryBank implements Bank {

    private final Map<AccountId, Money> balances = new HashMap<>();

    @Override
    public Account openAccount(UserId userId, Money initialBalance) {
        Objects.requireNonNull(userId, "userId must not be null");
        Objects.requireNonNull(initialBalance, "initialBalance must not be null");
        if (initialBalance.amount().signum() < 0) {
            throw new IllegalArgumentException("initialBalance must not be negative");
        }

        Account account = new Account(AccountId.newId(), userId);
        balances.put(account.id(), initialBalance);
        return account;
    }

    @Override
    public Money balanceOf(AccountId accountId) {
        Objects.requireNonNull(accountId, "accountId must not be null");
        Money balance = balances.get(accountId);
        if (balance == null) {
            throw new IllegalArgumentException("account does not exist");
        }
        return balance;
    }
}
