package com.example.banking;

import java.util.Objects;
import java.util.UUID;

public record AccountId(String value) {

    public AccountId {
        Objects.requireNonNull(value, "value must not be null");
        if (value.isBlank()) {
            throw new IllegalArgumentException("value must not be blank");
        }
    }

    public static AccountId newId() {
        return new AccountId(UUID.randomUUID().toString());
    }
}
