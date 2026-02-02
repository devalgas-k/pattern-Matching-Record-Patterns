package com.example.demo;

import com.example.demo.domain.*;
import com.example.demo.service.TransactionService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class TransactionServiceTest {

    @Autowired
    private TransactionService transactionService;

    @Test
    void testAuditTransaction() {
        assertThat(transactionService.auditTransaction(new Payment("P1", new BigDecimal("100"), "Amazon")))
                .contains("Paiement #P1 de 100€ chez Amazon");
        
        assertThat(transactionService.auditTransaction(new Transfer("T1", new BigDecimal("500"), "Acc1", "Acc2")))
                .contains("Virement #T1 de 500€ de Acc1 vers Acc2");
    }

    @Test
    void testIsHighValue() {
        assertThat(transactionService.isHighValue(new Payment("P1", new BigDecimal("1500"), "Amazon")))
                .isTrue();
        
        assertThat(transactionService.isHighValue(new Withdrawal("W1", new BigDecimal("100"), "ATM1")))
                .isFalse();
    }
}
