package com.example.banking;

import java.util.HashMap;
import java.util.Map;

public final class InMemoryBank implements Bank {

    private final Map<AccountId, Money> balances = new HashMap<>();

    @Override
    public Account openAccount(UserId userId, Money initialBalance) {
        Account account = new Account(AccountId.newId(), userId);
        balances.put(account.id(), initialBalance);
        return account;
    }

    @Override
    public Money balanceOf(AccountId accountId) {
        return balances.get(accountId);
    }
}
