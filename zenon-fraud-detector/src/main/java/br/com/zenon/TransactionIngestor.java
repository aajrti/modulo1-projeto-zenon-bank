package br.com.zenon;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

public class TransactionIngestor {
    public List<Transaction> read(String filename) {
        Path path = Path.of(filename);
        try {
            List<String> lines = Files.readAllLines(path);
            return lines.stream()
                    .skip(1)
                    .limit(1000)
                    .map(this::parceTransaction)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .toList();
        } catch (Exception ex) {
            throw new RuntimeException("Erro ao ler o arquivo: " + filename, ex);
        }
    }

    private Optional<Transaction> parceTransaction(String line) {
        try{
            String[] chunks = line.split(",");
            int step = Integer.parseInt(chunks[0]);
            TransactionType type = TransactionType.valueOf(chunks[1]);

            if(chunks[2].trim().isEmpty()) throw new IllegalArgumentException("O valor de amount não pode ser null ou vazio!");
            BigDecimal amount = new BigDecimal(chunks[2]);

            if(chunks[3].trim().isEmpty() || chunks[4].trim().isEmpty() || chunks[5].trim().isEmpty()) throw new IllegalArgumentException("O valor de origem não pode ser null ou vazio!");
            var origin = new TransactionCustomer(chunks[3], new BigDecimal(chunks[4]),new BigDecimal(chunks[5]));

            if(chunks[6].trim().isEmpty() || chunks[7].trim().isEmpty() || chunks[8].trim().isEmpty()) throw new IllegalArgumentException("O valor de recipient não pode ser null ou vazio!");
            var recipient = new TransactionCustomer(chunks[6], new BigDecimal(chunks[7]),new BigDecimal(chunks[8]));
            ;

            boolean isFraud = "1".equals(chunks[9]);
            boolean isFlaggedFraud = "1".equals(chunks[10]);

            BigDecimal originOldBalance = new BigDecimal(chunks[4]);
            BigDecimal originNewBalance = new BigDecimal(chunks[5]);

            return Optional.of(new Transaction(
                    step,
                    type,
                    amount,
                    origin,
                    recipient,
                    isFraud,
                    isFlaggedFraud));
        } catch (Exception e) {
            System.err.println("Erro ao fazer parse na lina: " + line + " | " + e);
//            e.printStackTrace();
            return Optional.empty();
        }
    }
}

