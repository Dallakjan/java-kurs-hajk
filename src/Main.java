import java.time.Year;
import java.util.*;

public class Main {
    public static void main(String[] args) {
//        Scanner scanner = new Scanner(System.in);
//
//        // 1
//        System.out.println("Podaj imię");
//        String firstName = scanner.nextLine().strip();
//        System.out.println("Podaj nazwisko");
//        String lastName = scanner.nextLine().strip();
//        System.out.println("Podaj email");
//        String email = scanner.nextLine().strip();
//        System.out.println("Podaj rok urodzenia");
//        String birthYear = scanner.nextLine().strip();
//        System.out.println("Podaj stawkę godzinową w groszach");
//        int hourlyWage = Integer.parseInt(scanner.nextLine().strip());
//        System.out.println("Liczba przepracowanych godzin");
//        int workedHours = Integer.parseInt(scanner.nextLine().strip());
//
//        // 2
//        String initial = firstName.charAt(0) + "." + lastName.charAt(0) + ".";
//        System.out.println("Inicjaly " + initial);
//        String login = (firstName.charAt(0) + lastName).toLowerCase();
//        System.out.println("Login " + login);
//        int atIndex = email.indexOf("@");
//        String maskedEmail = email.substring(0, 2) + "***" + email.substring(atIndex);
//        System.out.println("MaskedEmail " + maskedEmail);
//
//        // 3
//        int age = Year.now().getValue() - Integer.parseInt(birthYear);
//        System.out.println("Wiek " + age);
//        int salary = hourlyWage * workedHours;
//        System.out.printf("Wynagrodzenie %d,%02d zł%n", salary / 100, salary % 100);
//
//        // 4
//
//        int pln = salary / 100;
//        int cent = salary % 100;
//
//        String identifier = """
//                +--------------------------------+
//                ID pracownika - %s
//                Kwota - %d,%02d zł
//                +--------------------------------+
//                """;
//
//        System.out.printf(identifier, login, pln, cent);
//
//        // 5
//        System.out.println(email.contains("@"));
//        System.out.println(lastName == lastName.toUpperCase());
//        System.out.println(lastName.equalsIgnoreCase(lastName.toUpperCase()));
//
//        scanner.close();

//        Product product1 = new Product(
//                " ELEC-001 ",
//                " Laptop ",
//                1000
//        );
//
//        product1.addTag("elektronika");
//        product1.addTag("promocja");
//
//        System.out.println(product1);
//
//        product1.applyDiscount(10);
//        System.out.println(product1);
//
//        product1.raisePriceBy(10);
//        System.out.println(product1);
//
//        // Test zabezpieczenia listy
//        List<String> tagsTest = product1.getTags();
//
//        tagsTest.add("test");
//
//        System.out.println("Original tags: " + product1.getTags());
//        System.out.println("Modified copy: " + tagsTest);
//
//        // Test walidacji konstruktora
//        try {
//            Product product2 = new Product("", " ", -1000);
//        } catch (IllegalArgumentException e) {
//            System.out.println("Invalid product: " + e.getMessage());
//        }

//        HashSet<Product> products = new HashSet<>();

//        Product product1 = Product.of(" ELEC-001 ", " TEST ", 1000).addTags("test");
//        Product product2 = Product.fromCsvLine("ELEC-002;Laptop;3999.00");
////        Product product3 = new Product(product1);
//        Product product3 = Product.fromCsvLine("ELEC-003;Laptop;3999.00");
//        Product product4 = Product.fromCsvLine("ELEC-004;Laptop;3999.00");
//        Product product5 = Product.fromCsvLine("ELEC-005;Laptop;3999.00");

//        System.out.println(product1);
//        System.out.println(product2);
//        System.out.println(product3);
//        System.out.println("Liczba utworzonych produktów " + Product.getCreatedCount());
//        products.add(product1);
//        products.add(product2);
//        System.out.println("Rozmiar hashSet " + products.size());
//        products.add(product3);
//        System.out.println("Rozmiar hashSet po dodaniu kopii " + products.size());
//        System.out.println(product3.equals(product1));
//        System.out.println(product3 == product1);

//        System.out.println(product1.getDescription());

//        try {
//            Product productX = Product.fromCsvLine("ELEC-001;Laptop");
//            System.out.println(productX);
//        } catch (IllegalArgumentException e) {
//            System.out.println(e.getMessage());
//        }

//        List<Product> cart = List.of(
//                Product.of("GEN-001", "Książka", 49.90),
//                new Electronics(Product.of("ELEC-001", "Laptop", 3999.00), 24),
//                new Electronics(Product.of("ELEC-002", "Myszka", 99.00), 12),
//                new FoodProduct(Product.of("FOOD-001", "Ser", 25.00), "2026-08-20"),
//                new DigitalProduct(Product.of("DIG-001", "E-book", 29.00), "https://example.com/ebook")
//        );

//        double sum = 0;

//        for (Product p : cart) {
//            System.out.printf("%s | razem: %.2f zł%n", p.getDescription(), p.getTotalPrice());
//            sum += p.getTotalPrice();
//        }

//        System.out.printf("Suma koszyka: %.2f zł%n", sum);
//
//        Product laptop = new Electronics("lap-1", "Laptop", 1200, 24);
//        Product laptop2 = new Electronics("lap-2", "Laptop", 1300, 24);
//        Product laptop3 = new Electronics("lap-3", "Laptop", 2300, 24);
//        Product laptop4 = new Electronics("lap-4", "Laptop", 2400, 24);
//        Product laptop5 = new Electronics("lap-5", "Laptop", 5200, 24);
//        System.out.println(laptop.getLabel());
//
//        Warehouse warehouse = new Warehouse();
//
//        warehouse.add(laptop);
//        warehouse.add(laptop2);
//        warehouse.add(laptop3);
//        warehouse.add(laptop4);
//        warehouse.add(laptop5);
//
//        System.out.println(warehouse.count());
//        System.out.println(warehouse.findBySku("lap-1"));
//        System.out.println(warehouse.getAll());
//        System.out.println(warehouse.getTotalValue());

//        Product product1 = new Electronics("ELEC-001", "laptop", 1999, 24);
//        Product product2 = new FoodProduct("FD-001", "ser", 3.99, "2027-02-20");
//        Product product3 = new DigitalProduct("DG-001", "GTA VI", 249.99, "torrenty.pl");
//        Product product4 = new Electronics("ELEC-002", "laptop", 3999, 24);
//        Product product5 = new FoodProduct("FD-002", "chleb", 4.99, "2026-11-29");
//
//        DiscountPolicy noDiscount = new NoDiscount();
//        DiscountPolicy fixedAmountDiscount = new FixedAmountDiscount(10.00);
//        DiscountPolicy electronicDiscount = new ElectronicsOnlyDiscount();
//
//        ShoppingCart shoppingCart = new ShoppingCart(noDiscount);
//        shoppingCart.addProduct(product1);
//        shoppingCart.addProduct(product2);
//        shoppingCart.addProduct(product3);
//        shoppingCart.addProduct(product4);
//        shoppingCart.addProduct(product5);
//        System.out.println(shoppingCart.getReceipt());
//
//        ShoppingCart shoppingCart2 = new ShoppingCart(fixedAmountDiscount);
//        shoppingCart2.addProduct(product1);
//        shoppingCart2.addProduct(product2);
//        shoppingCart2.addProduct(product3);
//        shoppingCart2.addProduct(product4);
//        shoppingCart2.addProduct(product5);
//        System.out.println(shoppingCart2.getReceipt());
//
//        ShoppingCart shoppingCart3 = new ShoppingCart(electronicDiscount);
//        shoppingCart3.addProduct(product1);
//        shoppingCart3.addProduct(product2);
//        shoppingCart3.addProduct(product3);
//        shoppingCart3.addProduct(product4);
//        shoppingCart3.addProduct(product5);
//        System.out.println(shoppingCart3.getReceipt());
//
//        Warehouse<Product>  warehouse = new Warehouse<>();
//
//        warehouse.add(product1);
//        warehouse.add(product2);
//        warehouse.add(product3);
//        warehouse.add(product4);
//        warehouse.add(product5);
//
//        System.out.println(warehouse.count());
//
//        System.out.println(warehouse.findAll());
//
//        System.out.println(warehouse.findById("ELEC-001"));
//
//        warehouse.remove("ELEC-001");
//
//        System.out.println(warehouse.count());
//
//
//
//        Warehouse<Customer> customerWarehouse = new Warehouse<>();
//
//        Customer customer1 = new Customer("C-001", "Jan");
//        Customer customer2 = new Customer("C-002", "Adam");
//
//        customerWarehouse.add(customer1);
//        customerWarehouse.add(customer2);
//
//        System.out.println(customerWarehouse.count());
//        System.out.println(customerWarehouse.findAll());
//
//        System.out.println(customerWarehouse.findById("C-001"));
//
//        customerWarehouse.remove("C-001");
//
//        System.out.println(customerWarehouse.count());
//
//
//
//        List<Integer> numbers = List.of(5, 3, 1, 4, 2);
//
//        List<Integer> sortedNumbers = Warehouse.sortedCopy(numbers);
//
//        System.out.println(numbers);
//        System.out.println(sortedNumbers);
//
//
//        List<Electronics> electronics = List.of(
//                new Electronics("E-001", "Laptop", 1000, 24),
//                new Electronics("E-002", "Monitor", 500, 24)
//        );
//
//        System.out.println(Warehouse.sumPrices(electronics));

        List<ProductDTO> products = List.of(
                ProductDTO.fromCsvLine("ELEC-001;Laptop;3999.00;ELEKTRONIKA"),
                ProductDTO.fromCsvLine("ELEC-002;Myszka;99.00;ELEKTRONIKA"),
                ProductDTO.fromCsvLine("FD-001;Ser;25.00;SPOŻYWCZE"),
                ProductDTO.fromCsvLine("ALC-001;Wino;50.00;ALKOHOL"),
                ProductDTO.fromCsvLine("BK-001;Książka;40.00;KSIĄŻKI")
        );


        Receipt receipt = new Receipt("CART-001", products);
        System.out.println(receipt.getReceipt());


        EnumMap<Category, Integer> categoryCounts =
                new EnumMap<>(Category.class);

        for (ProductDTO product : products) {
            Category category = product.category();

            int count = categoryCounts.getOrDefault(category, 0);

            categoryCounts.put(category, count + 1);
        }

        System.out.println("Liczba produktów w kategoriach:");
        System.out.println(categoryCounts);


        System.out.println("Produkty wymagające weryfikacji wieku:");

        for (ProductDTO product : products) {
            if (product.category().isRequiresAgeVerification()) {
                System.out.println(product.name());
            }
        }
    }
}
