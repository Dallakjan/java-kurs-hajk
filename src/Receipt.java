import java.util.List;

public record Receipt(String cartId, List<ProductDTO> items) {

    public String getReceipt() {
        StringBuilder receipt = new StringBuilder();

        receipt.append("Paragon — ").append(cartId).append('\n');
        receipt.append("----------------------------------------\n");

        for (ProductDTO product : items) {
            receipt.append(String.format(
                    "%s (%s): %.2f zł%n",
                    product.name(),
                    product.sku(),
                    product.getGrossPrice()
            ));
        }

        receipt.append("----------------------------------------\n");
        receipt.append(String.format("Razem: %.2f zł%n", getTotal()));

        return receipt.toString();
    }

    public double getTotal() {
        double total = 0;

        for (ProductDTO product : items) {
            total += product.getGrossPrice();
        }

        return total;
    }
}