
import java.util.Scanner;

public class Sorting {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int packsAccpted = 0;
        int packsRejected = 0;
        int packsWeight = 0;
        double packsWeightAvg = 0;
        int feeSum = 0;

        String heaviestPackCode = "";
        int heaviestPackWeight = 0;

        String previousArea = "";
        int currentStreak = 0;
        int longestStreak = 0;
        String longestStreakArea = "";

        boolean loopEnd = false;

        while (true) {

            String packCode = "";
            String packWeight = "";
            int packWeightKg = 0;
            String packArea = "";

            boolean validCode = false;

            for (int i = 0; i < 3; i++) {

                System.out.println("Podaj kod paczki");
                packCode = sc.nextLine();

                if (packCode.equals("KONIEC")) {
                    loopEnd = true;
                    break;
                }

                if (packCode.length() >= 5 && packCode.contains("-")) {
                    validCode = true;
                    break;
                } else {
                    System.out.println("Podano błędny kod paczki");
                }
            }

            if (loopEnd) {
                break;
            }

            if (!validCode) {
                System.out.println("Paczka odrzucona");
                packsRejected++;
                continue;
            }

            while (true) {
                System.out.println("Podaj wagę paczki w gramach");
                packWeight = sc.nextLine();

                if (Integer.parseInt(packWeight) < 1 || Integer.parseInt(packWeight) > 30000) {
                    System.out.println("Błędna waga, spróbuj ponownie");
                } else {
                    packsWeight += Integer.parseInt(packWeight);
                    packWeightKg = (int) Math.ceil(Double.parseDouble(packWeight) / 1000.0);

                    if (Integer.parseInt(packWeight) > heaviestPackWeight) {
                        heaviestPackWeight = Integer.parseInt(packWeight);
                        heaviestPackCode = packCode;
                    }
                    break;
                }
            }

            while (true) {
                System.out.println("Podaj strefę paczki");
                packArea = sc.nextLine().trim().toUpperCase();

                if (packArea.equals("PL")
                        || packArea.equals("EU")
                        || packArea.equals("WORLD")) {
                    break;
                } else {
                    System.out.println("Błędna strefa");
                }
            }

            switch (packArea) {
                case "PL":
                    feeSum += 1200 + packWeightKg * 150;
                    break;
                case "EU":
                    feeSum += 2500 + packWeightKg * 400;
                    break;
                case "WORLD":
                    feeSum += 4900 + packWeightKg * 900;
                    break;
            }

            packsAccpted++;

            if (packArea.equals(previousArea)) {
                currentStreak++;
            } else {
                previousArea = packArea;
                currentStreak = 1;
            }

            if (currentStreak > longestStreak) {
                longestStreak = currentStreak;
                longestStreakArea = packArea;
            }
        }

        if (packsAccpted > 0) {
            packsWeightAvg = (double) packsWeight / packsAccpted;
        }

        String report = """
                Przyjęte paczki: %d
                Odrzucone paczki: %d
                Łączna waga paczek: %.2f kg
                Średnia waga paczki: %.2f kg
                Łączna opłata: %.2f zł
                Kod i waga najcięższej paczki: %s %.2f kg
                Najdłuższa seria paczek: %d x %s
                """;

        System.out.printf(
                report,
                packsAccpted,
                packsRejected,
                packsWeight / 1000.0,
                packsWeightAvg / 1000.0,
                feeSum / 100.0,
                heaviestPackCode,
                heaviestPackWeight / 1000.0,
                longestStreak,
                longestStreakArea
        );

        sc.close();
    }
}
