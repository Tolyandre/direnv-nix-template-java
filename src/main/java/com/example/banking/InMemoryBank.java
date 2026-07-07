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

    @Override
    public void depositBalance(AccountId accountId, Money amount) {
        Objects.requireNonNull(accountId, "accountId must not be null");
        Objects.requireNonNull(amount, "amount must not be null");
        if (amount.amount().signum() < 0) {
            throw new IllegalArgumentException("amount must not be negative");
        }

        Money currentBalance = balances.get(accountId);
        if (currentBalance == null) {
            throw new IllegalArgumentException("account does not exist");
        }

        balances.put(accountId, new Money(currentBalance.amount().add(amount.amount())));
    }

    @Override
    public void withdrawBalance(AccountId accountId, Money amount) {
        Objects.requireNonNull(accountId, "accountId must not be null");
        Objects.requireNonNull(amount, "amount must not be null");
        if (amount.amount().signum() < 0) {
            throw new IllegalArgumentException("amount must not be negative");
        }

        Money currentBalance = balances.get(accountId);
        if (currentBalance == null) {
            throw new IllegalArgumentException("account does not exist");
        }
        if (currentBalance.amount().compareTo(amount.amount()) < 0) {
            throw new IllegalArgumentException("insufficient funds");
        }

        balances.put(accountId, new Money(currentBalance.amount().subtract(amount.amount())));
    }
}
