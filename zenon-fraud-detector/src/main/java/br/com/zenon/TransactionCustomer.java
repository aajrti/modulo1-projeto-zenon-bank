package br.com.zenon;

import java.math.BigDecimal;
import java.util.Objects;

public record TransactionCustomer(String name, BigDecimal oldbalance, BigDecimal newbalance) {

    public TransactionCustomer {
        Objects.requireNonNull(name, "name");
        Objects.requireNonNull(oldbalance, "oldbalance");
        Objects.requireNonNull(newbalance, "newbalance");

        if(oldbalance.signum() < 0 || newbalance.signum() < 0) throw new IllegalArgumentException("O valor de oldbalance ou valor de newbalance não pode ser negativo! Valor de oldbalance: " + oldbalance + " Valor de newbalance: " + newbalance);
        if(name.trim().isEmpty()) throw new IllegalArgumentException("nome não pode ser vazio!");

    }
}
