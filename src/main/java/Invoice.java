import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.EnumMap;

public class Invoice {

    private final String currency;
    private final List<InvoiceLine> lines = new ArrayList<>();

    public Invoice(String currency) {
        this.currency = Money.zero(currency).currency();
    }

    public void addLine(InvoiceLine line) {
        if (!currency.equals(line.netValue().currency())) {
            throw new IllegalArgumentException(
                    "Waluty się nie zgadzają"
            );
        }

        lines.add(line);
    }

    public Money getTotalNet() {
        Money totalNet = Money.zero(currency);

        for (InvoiceLine line : lines) {
            totalNet = totalNet.add(line.netValue());
        }

        return totalNet;
    }

    public Money getTotalVat() {
        Money totalVat = Money.zero(currency);

        for (InvoiceLine line : lines) {
            totalVat = totalVat.add(line.vatValue());
        }

        return totalVat;
    }

    public Money getTotalGross() {
        return getTotalNet().add(getTotalVat());
    }

    public Map<Category, Money> getVatSummary() {
        Map<Category, Money> summary = new EnumMap<>(Category.class);

        for (InvoiceLine line : lines) {
            Category category = line.product().category();

            Money currentVat = summary.getOrDefault(
                    category, Money.zero(currency)
            );

            summary.put(
                    category,
                    currentVat.add(line.vatValue())
            );
        }

        return summary;
    }

    public String render() {
        StringBuilder invoice = new StringBuilder();

        invoice.append("""
                =====================================================================
                                         FAKTURA
                =====================================================================
                """);

        invoice.append(String.format(
                "%-15s %5s %15s %15s %15s%n",
                "Produkt", "Ilość", "Netto", "VAT", "Brutto"
        ));

        invoice.append("-".repeat(69)).append("\n");

        for (InvoiceLine line : lines) {
            invoice.append(String.format(
                    "%-15s %5d %15s %15s %15s%n",
                    line.product().name(),
                    line.quantity(),
                    line.netValue(),
                    line.vatValue(),
                    line.grossValue()
            ));
        }

        invoice.append("-".repeat(69)).append("\n");

        invoice.append(String.format(
                "Razem netto:  %s%n", getTotalNet()
        ));

        invoice.append(String.format(
                "Razem VAT:    %s%n", getTotalVat()
        ));

        invoice.append(String.format(
                "Razem brutto: %s%n", getTotalGross()
        ));

        invoice.append("\nPodsumowanie VAT:\n");

        for (Map.Entry<Category, Money> entry : getVatSummary().entrySet()) {
            invoice.append(String.format(
                    "%-15s %5.0f%% %15s%n",
                    entry.getKey().getDisplayName(),
                    entry.getKey().getVatRate() * 100,
                    entry.getValue()
            ));
        }

        return invoice.toString();
    }
}