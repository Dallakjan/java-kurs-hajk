//import java.util.*;
//
//public class ProductWarehouse extends Warehouse<LegacyProduct> {
//
//    public Optional<LegacyProduct> findCheapest() {
//        LegacyProduct cheapest = null;
//
//        for (LegacyProduct legacyProduct : findAll()) {
//            if (cheapest == null || cheapest.getPrice().isGreaterThan(legacyProduct.getPrice())) {
//                cheapest = legacyProduct;
//            }
//        }
//
//        return Optional.ofNullable(cheapest);
//    }
//
//    // Zadanie 1
//    public Optional<String> findSupplierName(String sku) {
//        return findById(sku)
//                .flatMap(product -> product.findSupplier())
//                .map(supplier -> supplier.name());
//    }
//
//    // Zadanie 2
//    public Optional<String> findSupplierEmail(String sku) {
//        return findById(sku)
//                .flatMap(product -> product.findSupplier())
//                .flatMap(supplier -> supplier.findEmail());
//    }
//
//    // Metoda pomocnicza do pobierania miasta
//    private Optional<String> cityOf(Supplier supplier) {
//        return supplier.findAddress()
//                .map(address -> address.city())
//                .map(city -> city.strip())
//                .filter(city -> !city.isBlank());
//    }
//
//    // Zadanie 3
//    public Optional<String> findSupplierCity(String sku) {
//        return findById(sku)
//                .flatMap(product -> product.findSupplier())
//                .flatMap(supplier -> cityOf(supplier))
//                .map(city -> city.toUpperCase(Locale.ROOT));
//    }
//
//    // Zadanie 4
//    public String getSupplierLabel(String sku) {
//        return findById(sku)
//                .flatMap(product -> product.findSupplier())
//                .filter(supplier -> supplier.name() != null
//                        && !supplier.name().isBlank())
//                .flatMap(supplier -> cityOf(supplier)
//                        .map(city -> "Dostawca: " + supplier.name() + " (" + city + ")"))
//                .orElse("Brak danych dostawcy");
//    }
//
//    // Zadanie 5
//    public Optional<String> findEmailForContact(String sku) {
//        return findById(sku)
//                .filter(product -> product.getStock() > 0)
//                .flatMap(product -> product.findSupplier())
//                .flatMap(supplier -> supplier.findEmail())
//                .filter(email -> email.contains("@"));
//    }
//
//    // Zadanie 6
//    public Optional<Address> findAddressOfCheapest() {
//        return findCheapest()
//                .flatMap(product -> product.findSupplier())
//                .flatMap(supplier -> supplier.findAddress());
//    }
//
//    // Zadanie 7
//    public String getShippingCity(String sku) {
//        return findById(sku)
//                .flatMap(product -> product.findSupplier())
//                .flatMap(supplier -> cityOf(supplier))
//                .orElse("magazyn centralny");
//    }
//
//    // Zadanie 8
//    public Optional<LegacyProduct> findBySkuAndMinStock(String sku, int minStock) {
//        return findById(sku)
//                .filter(product -> product.getStock() >= minStock);
//    }
//
//    // Zadanie 9
//    public List<String> collectSupplierCities() {
//        LinkedHashSet<String> cities = new LinkedHashSet<>();
//
//        for (LegacyProduct legacyProduct : findAll()) {
//            legacyProduct.findSupplier()
//                    .flatMap(supplier -> cityOf(supplier))
//                    .ifPresent(cities::add);
//        }
//
//        return List.copyOf(cities);
//    }
//
//    // Zadanie 10
//    public LegacyProduct getOrThrow(String sku) {
//        return findById(sku)
//                .orElseThrow(() -> new ProductNotFoundException(sku));
//    }
//
//    public OrderResult processOrder(List<String> skus) {
//        List<LegacyProduct> accepted = new ArrayList<>();
//        List<String> rejected = new ArrayList<>();
//
//        for (String sku : skus) {
//            try {
//                LegacyProduct legacyProduct = getOrThrow(sku);
//                legacyProduct.checkStock(1);
//                accepted.add(legacyProduct);
//            } catch (ProductNotFoundException | OutOfStockException e) {
//                rejected.add(e.getMessage());
//            }
//        }
//
//        return new OrderResult(accepted, rejected);
//    }
//}