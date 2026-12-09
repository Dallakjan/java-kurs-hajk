
import java.util.List;

public record Receipt(String cartId, List<ProductDTO> items) {

    public String getReceipt() {
        StringBuilder receipt = new StringBuilder();

        receipt.append("Paragon — ")
                .append(cartId)
                .append('\n');

        receipt.append("----------------------------------------\n");

        for (ProductDTO product : items) {
            receipt.append(String.format(
                    "%s (%s): %s%n",
                    product.name(),
                    product.sku(),
                    product.getGrossPrice()
            ));
        }

        receipt.append("----------------------------------------\n");
        receipt.append(String.format("Razem: %s%n", getTotal()));

        return receipt.toString();
    }

    public Money getTotal() {
        Money total = Money.zero("PLN");

        for (ProductDTO product : items) {
            total = total.add(product.getGrossPrice());
        }

        return total;
    }
}
