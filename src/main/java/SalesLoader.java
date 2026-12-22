import lombok.Getter;

import java.io.IOException;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;

@Getter
public class SalesLoader {

    private int loadedCount;
    private int skippedCount;

    public List<Sale> load(Path file) throws IOException {

        loadedCount = 0;
        skippedCount = 0;

        List<Sale> sales = new ArrayList<>();

        try (Stream<String> lines = Files.lines(file)) {

            var iterator = lines.skip(1).iterator();
            int lineNumber = 1;

            while (iterator.hasNext()) {

                Optional<Sale> sale = parseLine(iterator.next(), ++lineNumber);

                if (sale.isPresent()) {
                    sales.add(sale.get());
                    loadedCount++;
                } else {
                    skippedCount++;
                }
            }
        }

        return List.copyOf(sales);
    }

    public Optional<Sale> parseLine(String line, int lineNumber) {

        if (line == null || line.isBlank()) {
            return invalid(lineNumber, "pusta linia");
        }

        String[] fields = line.split(",", -1);

        if (fields.length != 6) {
            return invalid(lineNumber, "oczekiwano 6 pól, otrzymano " + fields.length);
        }

        if (fields[2].isBlank() || fields[3].isBlank()) {
            return invalid(lineNumber, "brak nazwy produktu lub kategorii");
        }

        String column = "product_id";

        try {
            LocalDate date = LocalDate.parse(fields[0].trim());
            int productId = Integer.parseInt(fields[1].trim());

            column = "quantity";
            int quantity = Integer.parseInt(fields[4].trim());

            column = "unit_price";
            BigDecimal price = new BigDecimal(fields[5].trim());

            return Optional.of(new Sale(date, productId, fields[2].trim(), fields[3].trim(), quantity, price));

        } catch (DateTimeParseException e) {
            return invalid(lineNumber, "nieprawidłowa data: " + fields[0]);

        } catch (NumberFormatException e) {
            return invalid(lineNumber, "nieprawidłowa liczba w kolumnie " + column);
        }
    }

    private Optional<Sale> invalid(int lineNumber, String reason) {
        System.err.println("Wiersz " + lineNumber + ": " + reason);
        return Optional.empty();
    }

}