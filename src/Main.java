import java.time.Year;
import java.util.*;

public class Main {
    public static void main(String[] args) {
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

        System.out.println("\n--- PD-13: Walidacja ---");

        ProductDTO validProduct =
                ProductDTO.fromCsvLine(
                        "ELEC-001;Laptop;3999.00;ELEKTRONIKA"
                );

        ProductDTO invalidProduct = new ProductDTO(
                "",
                "AAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAAA",
                -100,
                validProduct.category()
        );

        System.out.println("Poprawny produkt:");
        System.out.println(ProductValidator.validate(validProduct));

        System.out.println("Niepoprawny produkt:");
        System.out.println(ProductValidator.validate(invalidProduct));
    }
}
