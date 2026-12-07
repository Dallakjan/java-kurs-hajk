import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Product mouse = new Electronics("E-1", "Mysz", Money.of("100", "PLN"), 24);
        Product cheese = new FoodProduct("F-1", "Ser", Money.of("20", "PLN"), "2030-01-01");
        Product ebook = new DigitalProduct("D-1", "E-book", Money.of("10", "PLN"), "ebook.pdf");

        Warehouse<Product> warehouse = new Warehouse<>();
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
        ProductDTO invalid = new ProductDTO(" ", "Test", Money.zero("PLN"), Category.BOOKS);
        for (ProductDTO dto : List.of(valid, invalid)) {
            List<String> errors = ProductValidator.validate(dto);
            System.out.println(dto.name() + " — błędy: " + errors);
        }
    }
}
