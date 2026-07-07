package com.example.banking;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class UserIdTest {

    @Test
    void rejectsNullValue() {
        assertThrows(NullPointerException.class, () -> new UserId(null));
    }

    @Test
    void rejectsBlankValue() {
        assertThrows(IllegalArgumentException.class, () -> new UserId(" "));
    }
}
