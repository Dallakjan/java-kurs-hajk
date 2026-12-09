import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Address address = new Address("Polna 2", "Łódź", "90-001");

        Supplier tech = new Supplier("TechPol", address, "biuro@tech.example");
        Supplier dairy = new Supplier("Mleczarnia", address, null);

        Product mouse = new Electronics(
                "E-1", "Mysz", Money.of("100", "PLN"), 24, 10, tech
        );

        Product cheese = new FoodProduct(
                "F-1", "Ser", Money.of("20", "PLN"), "2030-01-01", 5, dairy
        );

        Product ebook = new DigitalProduct(
                "D-1", "E-book", Money.of("10", "PLN"), "ebook.pdf"
        );

        ProductWarehouse warehouse = new ProductWarehouse();

        warehouse.add(mouse);
        warehouse.add(cheese);
        warehouse.add(ebook);

        ShoppingCart cart = new ShoppingCart(new PercentageDiscount(10));

        cart.add(warehouse.findById("E-1").orElseThrow(), 2);
        cart.add(cheese, 1);
        cart.add(ebook, 1);

        System.out.println(cart.generateReceipt());

        System.out.println("Według nazwy:");

        for (Product p : cart.getSortedBy(Comparator.comparing(Product::getName))) {
            System.out.println(p.getLabel());
        }

        cart.remove("E-1");

        System.out.println("Po usunięciu obu myszy: " + cart.getTotal());

        ProductDTO valid = ProductDTO.from(mouse);

        ProductDTO invalid = new ProductDTO(
                " ", "Test", Money.zero("PLN"), Category.BOOKS
        );

        for (ProductDTO dto : List.of(valid, invalid)) {
            List<String> errors = ProductValidator.validate(dto);
            System.out.println(dto.name() + " — błędy: " + errors);
        }

        // PD-16

        System.out.println("PD-16 — Łańcuch dostaw");

        // 1
        System.out.println(warehouse.findSupplierName("E-1"));

        // 2
        System.out.println(warehouse.findSupplierEmail("E-1"));

        // 3
        System.out.println(warehouse.findSupplierCity("F-1"));

        // 4
        System.out.println(warehouse.getSupplierLabel("E-1"));
        System.out.println(warehouse.getSupplierLabel("D-1"));

        // 5
        System.out.println(warehouse.findEmailForContact("E-1"));

        // 6
        System.out.println(warehouse.findAddressOfCheapest());

        // 7
        System.out.println(warehouse.getShippingCity("D-1"));

        // 8
        System.out.println(
                warehouse.findBySkuAndMinStock("F-1", 5)
                        .map(Product::getName)
        );

        // 9
        System.out.println(warehouse.collectSupplierCities());

        // 10
        System.out.println(warehouse.getOrThrow("E-1").getName());

        // PD-17

        OrderResult result = warehouse.processOrder(
                List.of("E-1", "X-99", "F-1", "D-1")
        );

        for (Product product : result.accepted()) {
            System.out.println("Przyjęto: " + product.getSku());
        }

        for (String error : result.rejected()) {
            System.out.println("Odrzucono: " + error);
        }
    }
}