
import java.util.Locale;

public record ProductDTO(

        @NotBlank(message = "SKU cannot be blank")
        @MaxLength(value = 20, message = "SKU is too long")
        String sku,

        @NotBlank(message = "Name cannot be blank")
        @MaxLength(value = 50, message = "Name is too long")
        String name,

        @Positive(message = "Price must be positive")
        Money netPrice,

        Category category

) {
    public ProductDTO {
        if (sku != null) {
            sku = sku.trim().toUpperCase(Locale.ROOT);
        }
    }

    public Money getGrossPrice() {
        return category.calculateGross(netPrice);
    }

    public static ProductDTO from(Product p) {
        return new ProductDTO(
                p.getSku(),
                p.getName(),
                p.getNetPrice(),
                p.getCategory()
        );
    }

    public static ProductDTO fromCsvLine(String line) {
        String[] fields = line.split(";", -1);

        if (fields.length != 4) {
            throw new IllegalArgumentException("Invalid CSV line");
        }

        for (Category category : Category.values()) {
            if (category.getDisplayName().equalsIgnoreCase(fields[3])) {
                return new ProductDTO(
                        fields[0],
                        fields[1],
                        Money.of(fields[2], "PLN"),
                        category
                );
            }
        }

        throw new IllegalArgumentException("Unknown category");
    }
}
