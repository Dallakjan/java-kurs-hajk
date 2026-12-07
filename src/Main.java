public class Main {

    public static void main(String[] args) {

        Invoice invoice = new Invoice("PLN");

        invoice.addLine(new InvoiceLine(
                new ProductDTO(
                        "ELEC-001",
                        "Laptop",
                        Money.of("3999", "PLN"),
                        Category.ELECTRONICS
                ), 1
        ));

        invoice.addLine(new InvoiceLine(
                new ProductDTO(
                        "ELEC-002",
                        "Myszka",
                        Money.of("99", "PLN"),
                        Category.ELECTRONICS
                ), 2
        ));

        invoice.addLine(new InvoiceLine(
                new ProductDTO(
                        "FD-001",
                        "Ser",
                        Money.of("25", "PLN"),
                        Category.GROCERIES
                ), 3
        ));

        invoice.addLine(new InvoiceLine(
                new ProductDTO(
                        "ALC-001",
                        "Wino",
                        Money.of("50", "PLN"),
                        Category.ALCOHOL
                ), 2
        ));

        invoice.addLine(new InvoiceLine(
                new ProductDTO(
                        "BK-001",
                        "Książka",
                        Money.of("40", "PLN"),
                        Category.BOOKS
                ), 1
        ));

        System.out.println(invoice.render());
    }
}