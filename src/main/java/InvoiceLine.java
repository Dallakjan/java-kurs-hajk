public record InvoiceLine(ProductDTO product, int quantity) {

    public InvoiceLine {
        if (product == null || quantity <= 0) {
            throw new ShopException("Invalid invoice line");
        }
    }

    public Money netValue() {
        return product.netPrice().multiply(quantity);
    }

    public Money vatValue() {
        return netValue().applyPercent(
                product.category().getVatRate() * 100
        );
    }

    public Money grossValue() {
        return netValue().add(vatValue());
    }
}