import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import static java.util.Comparator.comparing;
import static java.util.stream.Collectors.*;

public class SalesAnalyzer {

    public BigDecimal totalRevenue(List<Sale> sales) {
        return sales.stream().map(Sale::revenue).reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public List<Sale> topByRevenue(List<Sale> sales, int limit) {
        return sales.stream().sorted(comparing(Sale::revenue).reversed()).limit(limit).toList();
    }

    public Map<String, BigDecimal> revenueByCategory(List<Sale> sales) {

        Map<String, BigDecimal> totals = sales.stream().collect(groupingBy(Sale::category, reducing(BigDecimal.ZERO, Sale::revenue, BigDecimal::add)));

        Map<String, BigDecimal> sorted = new LinkedHashMap<>();

        totals.entrySet().stream().sorted(Map.Entry.<String, BigDecimal>comparingByValue().reversed().thenComparing(Map.Entry.comparingByKey())).forEachOrdered(entry -> sorted.put(entry.getKey(), entry.getValue()));

        return sorted;
    }

    public Map<String, BigDecimal> averagePriceByCategory(List<Sale> sales) {
        return sales.stream().collect(groupingBy(Sale::category, collectingAndThen(toList(), this::averagePrice)));
    }

    private BigDecimal averagePrice(List<Sale> sales) {

        BigDecimal sum = sales.stream().map(Sale::unitPrice).reduce(BigDecimal.ZERO, BigDecimal::add);

        return sum.divide(BigDecimal.valueOf(sales.size()), 2, RoundingMode.HALF_UP);
    }

    public Optional<LocalDate> bestSellingDay(List<Sale> sales) {
        return sales.stream().collect(groupingBy(Sale::date, reducing(BigDecimal.ZERO, Sale::revenue, BigDecimal::add))).entrySet().stream().max(Map.Entry.comparingByValue()).map(Map.Entry::getKey);
    }

    public List<CategorySummary> categorySummaries(List<Sale> sales) {

        Map<String, Long> counts = sales.stream().collect(groupingBy(Sale::category, summingLong(Sale::quantity)));

        Map<String, BigDecimal> averages = averagePriceByCategory(sales);

        return revenueByCategory(sales).entrySet().stream().map(entry -> new CategorySummary(entry.getKey(), counts.get(entry.getKey()), entry.getValue(), averages.get(entry.getKey()))).toList();
    }
}