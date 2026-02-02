package com.example.demo.domain;

import java.math.BigDecimal;

public sealed interface Transaction permits Payment, Transfer, Withdrawal {
    String id();
    BigDecimal amount();
}
