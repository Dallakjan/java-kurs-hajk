import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

import static java.math.BigDecimal.*;

public record Money(BigDecimal amount, String currency) {
    public Money {
        if (amount == null || amount.compareTo(ZERO) < 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        if (currency == null || currency.isBlank()) {
            throw new IllegalArgumentException("Invalid currency");
        }

        currency = currency.trim().toUpperCase();
        amount = amount.setScale(2, RoundingMode.HALF_UP);
    }

    public Money add(Money other) {
        if (!Objects.equals(other.currency, this.currency)) {
            throw new IllegalArgumentException("Waluty się nie zgadzają");
        }

        return new Money(amount.add(other.amount), currency);
    }

    public Money subtract(Money other) {
        if (!Objects.equals(other.currency, this.currency)) {
            throw new IllegalArgumentException("Waluty się nie zgadzają");
        }

        if (amount.subtract(other.amount).compareTo(ZERO) < 0) {
            throw new IllegalArgumentException("Wartość konta nie moze być mnijesza od 0");
        }

        return new Money(amount.subtract(other.amount), currency);
    }

    public Money multiply(int quantity) {
        return new Money(amount.multiply(BigDecimal.valueOf(quantity)), currency);
    }

    public Money applyPercent(double percent) {
        return new Money(
                amount.multiply(BigDecimal.valueOf(percent))
                        .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP),
                currency
        );
    }

    public boolean isGreaterThan(Money other) {
        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException("Waluty się nie zgadzają");
        }

        return amount.compareTo(other.amount) > 0;
    }

    static Money zero(String currency) {
        return new Money(BigDecimal.ZERO, currency);
    }

    static Money of(String amount, String currency) {
        return new Money(new BigDecimal(amount), currency);
    }

    @Override
    public String toString() {
        return String.format("%,.2f %s", this.amount, this.currency);
    }
}
