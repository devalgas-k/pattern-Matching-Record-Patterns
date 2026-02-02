package com.example.demo.domain;

import java.math.BigDecimal;

public record Transfer(String id, BigDecimal amount, String fromAccount, String toAccount) implements Transaction { }
