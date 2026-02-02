package com.example.demo.domain;

import java.math.BigDecimal;

public record Withdrawal(String id, BigDecimal amount, String atmId) implements Transaction { }
