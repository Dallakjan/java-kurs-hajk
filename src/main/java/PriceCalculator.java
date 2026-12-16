import java.math.BigDecimal;
import java.util.Locale;
import java.util.function.Function;

public class PriceCalculator {

    public static final Function<Product, BigDecimal> BASE_PRICE = Product::price;

    public static final Function<BigDecimal, BigDecimal> WITH_VAT = price -> price.multiply(new BigDecimal("1.23"));

    public static final Function<BigDecimal, BigDecimal> WITH_SHIPPING = price -> price.add(new BigDecimal("15"));

    public static final Function<BigDecimal, String> FORMAT = price -> String.format(Locale.forLanguageTag("pl-PL"), "%,.2f zł", price).replace('\u202F', ' ').replace('\u00A0', ' ');

    public static final Function<Product, String> fullPriceLabel = BASE_PRICE.andThen(WITH_VAT).andThen(WITH_SHIPPING).andThen(FORMAT);

    public static Function<BigDecimal, BigDecimal> discount(BigDecimal percent) {
        BigDecimal factor = BigDecimal.ONE.subtract(percent.movePointLeft(2));

        return price -> price.multiply(factor);
    }
}