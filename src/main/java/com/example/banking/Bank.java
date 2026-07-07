package com.example.banking;

public interface Bank {

    Account openAccount(UserId userId, Money initialBalance);

    Money balanceOf(AccountId accountId);

    void depositBalance(AccountId accountId, Money amount);

    void withdrawBalance(AccountId accountId, Money amount);
}
