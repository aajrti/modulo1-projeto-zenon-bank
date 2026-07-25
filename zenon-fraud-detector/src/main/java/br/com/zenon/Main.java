package br.com.zenon;

import java.math.BigDecimal;
import java.util.List;

public class Main {
    void main(){
        var t1 = new Transaction(1, TransactionType.PAYMENT, new BigDecimal("9838.64"),
                new TransactionCustomer("C1231006815", new BigDecimal("170136.0"), new BigDecimal("160296.36")),
                new TransactionCustomer("M1979787155", new BigDecimal("0.0"), new BigDecimal("0.0")),
                false, false);

        var t2 = new Transaction(1, TransactionType.PAYMENT, new BigDecimal("1864.28"),
                new TransactionCustomer("C1666544295", new BigDecimal("21249.0"), new BigDecimal("19384.72")),
                new TransactionCustomer("M2044282225", new BigDecimal("0.0"), new BigDecimal("0.0")),
                false, false);

        var t3 = new Transaction(1, TransactionType.TRANSFER, new BigDecimal("181.0"),
                new TransactionCustomer("C1305486145", new BigDecimal("181.0"), new BigDecimal("0.0")),
                new TransactionCustomer("C553264065", new BigDecimal("0.0"), new BigDecimal("0.0")),
                true, false);

        IO.println(t1);
        IO.println(t2);
        IO.println(t3);

        IO.println("-------------------------------------------------------------");

        var transactionIngestor = new TransactionIngestor();
        List<Transaction> transactions = transactionIngestor.read("data/PS_20174392719_1491204439457_log.csv");
        transactions.stream().limit(10).forEach(IO::println);

        IO.println("-------------------------------------------------------------");

        List<Transaction> transactionsBadData = transactionIngestor.read("data/paysim_with_bad_data.csv");
        IO.println(transactionsBadData.size());
        transactionsBadData.forEach(IO::println);
    }
}
