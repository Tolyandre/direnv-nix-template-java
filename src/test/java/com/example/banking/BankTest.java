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
    void doesNotGetBalanceForMissingAccount() {
        Bank bank = bank();

        assertThrows(IllegalArgumentException.class, () -> bank.balanceOf(new AccountId("missing-account")));
    }
}
