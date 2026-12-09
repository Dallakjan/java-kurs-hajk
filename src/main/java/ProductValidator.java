
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ProductValidator {

    static List<String> validate(Object obj) {

        List<String> errors = new ArrayList<>();

        for (Field field : obj.getClass().getDeclaredFields()) {

            field.setAccessible(true);

            try {

                Object value = field.get(obj);

                // NotBlank
                if (field.isAnnotationPresent(NotBlank.class)) {

                    NotBlank annotation =
                            field.getAnnotation(NotBlank.class);

                    if (!(value instanceof String text)
                            || text.isBlank()) {

                        errors.add(field.getName() + ": "
                                + annotation.message());
                    }
                }

                // Positive
                if (field.isAnnotationPresent(Positive.class)) {

                    Positive annotation =
                            field.getAnnotation(Positive.class);

                    boolean isPositive = false;

                    if (value instanceof Money money) {

                        isPositive = money.amount()
                                .compareTo(BigDecimal.ZERO) > 0;

                    } else if (value instanceof Number number) {

                        isPositive = number.doubleValue() > 0;
                    }

                    if (!isPositive) {
                        errors.add(field.getName() + ": "
                                + annotation.message());
                    }
                }

                // MaxLength
                if (field.isAnnotationPresent(MaxLength.class)) {

                    MaxLength annotation =
                            field.getAnnotation(MaxLength.class);

                    if (value instanceof String text
                            && text.length() > annotation.value()) {

                        errors.add(field.getName() + ": "
                                + annotation.message()
                                + " (max: " + annotation.value() + ")");
                    }
                }

            } catch (IllegalAccessException e) {
                throw new RuntimeException(e);
            }
        }

        return errors;
    }
}
