import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class InvalidPriceException extends ShopException {

    private final BigDecimal price;

    public InvalidPriceException(BigDecimal price) {
        super("Nieprawidłowa cena: " + price);
        this.price = price;
    }
}