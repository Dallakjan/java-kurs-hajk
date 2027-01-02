import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) throws IOException {

        Path input = Path.of("sales.csv");
        Path json = Path.of("report.json");
        Path csv = Path.of("categories.csv");
        Path api = Path.of("api-response.json");

        List<String> rows = new ArrayList<>();

        rows.add("date,product_id,product_name,category,quantity,unit_price");

        for (int day = 1; day <= 6; day++) {

            LocalDate date = LocalDate.of(2026, 1, day);

            rows.add(date + ",1,Mysz,Elektronika," + day + ",99.99");
            rows.add(date + ",2,Biurko,Meble,1,800.00");
            rows.add(date + ",3,Piłka,Sport,3,49.50");
            rows.add(date + ",4,Kawa,Żywność,4,30.00");
            rows.add(date + ",5,Java,Książki,2,75.90");
        }

        rows.add(4, "2026-01-01,6,Kabel");
        rows.add(9, "2026-01-02,1,Mysz,Elektronika,dwa,99.99");
        rows.add(15, "2026-02-30,2,Biurko,Meble,1,800.00");
        rows.add(20, "");

        Files.write(input, rows);

        // CZĘŚĆ 1

        SalesLoader loader = new SalesLoader();

        List<Sale> sales = loader.load(input);

        System.out.println("Wczytano: " + loader.getLoadedCount());
        System.out.println("Pominięto: " + loader.getSkippedCount());

        // CZĘŚĆ 2

        SalesAnalyzer analyzer = new SalesAnalyzer();

        Report report = new Report(LocalDate.now(), loader.getLoadedCount(), loader.getSkippedCount(), analyzer.totalRevenue(sales), analyzer.topByRevenue(sales, 5), analyzer.categorySummaries(sales));

        System.out.println("Łączny przychód: " + report.totalRevenue());
        System.out.println("Najlepszy dzień: " + analyzer.bestSellingDay(sales).orElseThrow());
        System.out.println("Przychody: " + analyzer.revenueByCategory(sales));
        System.out.println("Średnie ceny: " + analyzer.averagePriceByCategory(sales));

        // CZĘŚĆ 3

        ReportService service = new ReportService();

        service.exportJson(report, json);
        service.exportCsv(report.categories(), csv);

        Report loaded = service.loadReport(json);

        if (loaded.totalRevenue().compareTo(report.totalRevenue()) != 0) {
            throw new IllegalStateException("Przychód zmienił się po odczycie raportu");
        }

        System.out.println("Przychód po odczycie JSON jest zgodny.");

        // CZĘŚĆ 4

        Files.writeString(api, """
                {
                  "status": "ok",
                  "meta": {
                    "requestId": "abc-123",
                    "durationMs": 42
                  },
                  "data": {
                    "sales": [
                      {
                        "date": "2026-01-01",
                        "productId": 1,
                        "productName": "Mysz",
                        "category": "Elektronika",
                        "quantity": 2,
                        "unitPrice": 99.99
                      },
                      {
                        "date": "2026-01-02",
                        "productId": 2,
                        "productName": "Biurko",
                        "category": "Meble",
                        "quantity": 1,
                        "unitPrice": 800.00
                      },
                      {
                        "date": "2026-01-03",
                        "productId": 3,
                        "productName": "Piłka",
                        "category": "Sport",
                        "quantity": 3,
                        "unitPrice": 49.50
                      }
                    ]
                  }
                }
                """);

        List<Sale> apiSales = service.readFromApiResponse(api);

        System.out.println("Liczba sprzedaży z API: " + apiSales.size());

        apiSales.forEach(System.out::println);
    }
}