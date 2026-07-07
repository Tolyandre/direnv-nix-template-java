package com.example.banking;

import java.math.BigDecimal;
import java.util.Objects;

public record Money(BigDecimal amount) {

    public static final Money ZERO = new Money(BigDecimal.ZERO);

    public Money(String amount) {
        this(new BigDecimal(amount));
    }

    public Money {
        Objects.requireNonNull(amount, "amount must not be null");
    }
}
