
import java.util.ArrayList;
import java.util.List;

public enum Category {

    ELECTRONICS("Elektronika", 0.23, false),
    GROCERIES("Spożywcze", 0.05, false),
    ALCOHOL("Alkohol", 0.23, true),
    BOOKS("Książki", 0.05, false);

    private final String displayName;
    private final double vatRate;
    private final boolean requiresAgeVerification;

    Category(String displayName, double vatRate, boolean requiresAgeVerification) {
        this.displayName = displayName;
        this.vatRate = vatRate;
        this.requiresAgeVerification = requiresAgeVerification;
    }

    public Money calculateGross(Money net) {
        return net.add(net.applyPercent(vatRate * 100));
    }

    public String getDisplayName() {
        return displayName;
    }

    public double getVatRate() {
        return vatRate;
    }

    public boolean isRequiresAgeVerification() {
        return requiresAgeVerification;
    }

    static List<Category> withoutAgeCheck() {
        List<Category> categories = new ArrayList<>();

        for (Category category : Category.values()) {
            if (!category.requiresAgeVerification) {
                categories.add(category);
            }
        }

        return categories;
    }
}
