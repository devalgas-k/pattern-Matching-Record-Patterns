package com.example.demo.domain;

import java.math.BigDecimal;

public record Payment(String id, BigDecimal amount, String merchant) implements Transaction { }
