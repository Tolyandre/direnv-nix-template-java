package com.example.banking;

public interface Bank {

    Account openAccount(UserId userId, Money initialBalance);

    Money balanceOf(AccountId accountId);
}
