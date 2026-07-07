package com.example.banking;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class BankTest {

    private static final UserId USER_ID = new UserId("user-1");
    private static final Money INITIAL_BALANCE = new Money("100.00");

    private Bank bank() {
        return new InMemoryBank();
    }

    @Test
    void opensAnAccountForUser() {
        Bank bank = bank();

        Account account = bank.openAccount(USER_ID, INITIAL_BALANCE);

        assertNotNull(account);
        assertNotNull(account.id());
        assertEquals(USER_ID, account.userId());
    }

    @Test
    void openedAccountStartsWithInitialBalance() {
        Bank bank = bank();

        Account account = bank.openAccount(USER_ID, INITIAL_BALANCE);

        assertEquals(INITIAL_BALANCE, bank.balanceOf(account.id()));
    }

    @Test
    void doesNotOpenAccountWithoutUser() {
        Bank bank = bank();

        assertThrows(NullPointerException.class, () -> bank.openAccount(null, INITIAL_BALANCE));
    }

    @Test
    void doesNotOpenAccountWithNegativeInitialBalance() {
        Bank bank = bank();

        assertThrows(IllegalArgumentException.class, () -> bank.openAccount(USER_ID, new Money("-1.00")));
    }

    @Test
    void depositsBalanceIntoAccount() {
        Bank bank = bank();
        Account account = bank.openAccount(USER_ID, INITIAL_BALANCE);

        bank.depositBalance(account.id(), new Money("25.00"));

        assertEquals(new Money("125.00"), bank.balanceOf(account.id()));
    }

    @Test
    void withdrawsBalanceFromAccount() {
        Bank bank = bank();
        Account account = bank.openAccount(USER_ID, INITIAL_BALANCE);

        bank.withdrawBalance(account.id(), new Money("25.00"));

        assertEquals(new Money("75.00"), bank.balanceOf(account.id()));
    }

    @Test
    void doesNotDepositToMissingAccount() {
        Bank bank = bank();

        assertThrows(IllegalArgumentException.class, () -> bank.depositBalance(new AccountId("missing-account"), new Money("25.00")));
    }

    @Test
    void doesNotWithdrawFromMissingAccount() {
        Bank bank = bank();

        assertThrows(IllegalArgumentException.class, () -> bank.withdrawBalance(new AccountId("missing-account"), new Money("25.00")));
    }

    @Test
    void doesNotWithdrawMoreThanAvailableBalance() {
        Bank bank = bank();
        Account account = bank.openAccount(USER_ID, INITIAL_BALANCE);

        assertThrows(IllegalArgumentException.class, () -> bank.withdrawBalance(account.id(), new Money("150.00")));
    }

    @Test
    void doesNotDepositNegativeAmount() {
        Bank bank = bank();
        Account account = bank.openAccount(USER_ID, INITIAL_BALANCE);

        assertThrows(IllegalArgumentException.class, () -> bank.depositBalance(account.id(), new Money("-1.00")));
    }

    @Test
    void doesNotWithdrawNegativeAmount() {
        Bank bank = bank();
        Account account = bank.openAccount(USER_ID, INITIAL_BALANCE);

        assertThrows(IllegalArgumentException.class, () -> bank.withdrawBalance(account.id(), new Money("-1.00")));
    }

    @Test
    void doesNotDepositWithoutAccount() {
        Bank bank = bank();

        assertThrows(NullPointerException.class, () -> bank.depositBalance(null, new Money("25.00")));
    }

    @Test
    void doesNotWithdrawWithoutAccount() {
        Bank bank = bank();

        assertThrows(NullPointerException.class, () -> bank.withdrawBalance(null, new Money("25.00")));
    }

    @Test
    void doesNotDepositWithoutAmount() {
        Bank bank = bank();
        Account account = bank.openAccount(USER_ID, INITIAL_BALANCE);

        assertThrows(NullPointerException.class, () -> bank.depositBalance(account.id(), null));
    }

    @Test
    void doesNotWithdrawWithoutAmount() {
        Bank bank = bank();
        Account account = bank.openAccount(USER_ID, INITIAL_BALANCE);

        assertThrows(NullPointerException.class, () -> bank.withdrawBalance(account.id(), null));
    }

    @Test
    void doesNotGetBalanceForMissingAccount() {
        Bank bank = bank();

        assertThrows(IllegalArgumentException.class, () -> bank.balanceOf(new AccountId("missing-account")));
    }
}
