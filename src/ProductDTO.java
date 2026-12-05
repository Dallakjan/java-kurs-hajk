public record ProductDTO(
        String sku,
        String name,
        double netPrice,
        Category category
) {
    public ProductDTO {
        if (sku == null || sku.isBlank()) {
            throw new IllegalArgumentException("SKU cannot be blank");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be blank");
        }

        if (netPrice <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }

        if (category == null) {
            throw new IllegalArgumentException("Category cannot be null");
        }

        sku = sku.trim().toUpperCase();
    }

    public double getGrossPrice() {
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
                        Double.parseDouble(fields[2]),
                        category
                );
            }
        }

        throw new IllegalArgumentException("Unknown category");
    }
}