import java.util.Arrays;
import java.util.regex.Pattern;

public class LoyaltyCard {
    public static void main(String[] args) {
        String report = """
                ---------------
                Karta numer %s
                Suma numerów %d
                Suma wydana %s
                Suma punktów %d
                Pasek %s
                """;

        String[] cardNumbers = {"LC-123456", "LC-234567", "LC-ABCDEF"};
        int[] moneySpent = {1000, 12345, 10};

        for (int i = 0; i < cardNumbers.length; i++) {
            if (!hasValidFormat(cardNumbers[i])) {
                System.out.println("❌ Format odrzucony ❌");
                continue;
            }


            System.out.printf(report,
                    cardNumbers[i],
                    digitSum(cardNumbers[i]),
                    formatMoney(moneySpent[i]),
                    pointsFor(moneySpent[i]),
                    drawBar(pointsFor(moneySpent[i]))
            );

        }

        System.out.println(digitSum("LC-12345"));
        System.out.println(digitSumRecursive(12345));
    }

    public static boolean hasValidFormat(String card) {
        return card.length() == 9 && card.startsWith("LC-") && Pattern.matches("LC-[0-9]+", card);
    }

    public static int digitSum(String card) {
        int sum = 0;

        for (int i = 3; i < card.length(); i++) {
            sum += card.charAt(i) - '0';
        }

        return sum;
    }

    public static int digitSumRecursive(int number) {
        if (number < 10) {
            return number;
        }

        return (number % 10) + digitSumRecursive(number / 10);
    }

    public static int pointsFor(int cents) {
        return cents / 10_000;
    }

    public static String drawBar(int points) {
        StringBuilder bar = new StringBuilder();
        bar.repeat("#", Math.max(0, points));
        return bar.toString();
    }

    // 2
    public static String formatMoney(int cents) {
        return formatMoney(cents, "zł");
    }

    public static String formatMoney(int cents, String currency) {
        int pln = cents / 100;
        int centsToDisp = cents % 100;

        return pln + "," + String.format("%02d", centsToDisp) + " " + currency;
    }
}
