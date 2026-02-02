package com.example.demo.service;

import com.example.demo.domain.*;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    public String auditTransaction(Transaction transaction) {
        return switch (transaction) {
            case Payment(String id, var amount, String merchant) -> 
                "Paiement #" + id + " de " + amount + "€ chez " + merchant;
            case Transfer(String id, var amount, String from, String to) -> 
                "Virement #" + id + " de " + amount + "€ de " + from + " vers " + to;
            case Withdrawal(String id, var amount, String atm) -> 
                "Retrait #" + id + " de " + amount + "€ au distributeur " + atm;
        };
    }

    public boolean isHighValue(Transaction transaction) {
        return switch (transaction) {
            case Payment(String id, java.math.BigDecimal amount, String merchant) -> amount.doubleValue() > 1000;
            case Transfer(String id, java.math.BigDecimal amount, String from, String to) -> amount.doubleValue() > 5000;
            case Withdrawal(String id, java.math.BigDecimal amount, String atm) -> amount.doubleValue() > 500;
        };
    }
}
