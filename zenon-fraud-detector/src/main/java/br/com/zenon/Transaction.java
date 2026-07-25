package br.com.zenon;

import java.math.BigDecimal;
import java.util.Objects;

public record Transaction(int step, TransactionType type, BigDecimal amount, TransactionCustomer origin,
                          TransactionCustomer recipient, boolean isFraud, boolean isFlaggedFraud) {

    public Transaction{

        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(amount, "amount");
        Objects.requireNonNull(origin, "origin");
        Objects.requireNonNull(recipient, "recipient");

        if(step <= 0) throw new IllegalArgumentException("O valor de step deve ser positivo. Valor atual do step: " + step);
        if(amount.signum() < 0) throw new IllegalArgumentException("O valor de amount não pode ser negativo. Valor atual do amount: " + amount);

    }
}