import java.util.Scanner;

public class Parking {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String errorMessage = "Błędna wartość";

        System.out.println("Podaj godzinę wjazdu 0-23");
        int enterTime = Integer.parseInt(scanner.nextLine());

        if (enterTime < 0 || enterTime > 23) {
            System.out.println(errorMessage);
            return;
        }

        System.out.println("Podaj godzinę wyjazdu 0-23");
        int exitTime = Integer.parseInt(scanner.nextLine());

        if (exitTime < 0 || exitTime > 23 || exitTime <= enterTime) {
            System.out.println(errorMessage);
            return;
        }

        System.out.println("Podaj typ pojazdu OSOBOWY/DOSTAWCZY/MOTOCYKL");
        String vehicleType = scanner.nextLine();

        System.out.println("Czy posiadasz abonament TAK/NIE");
        String ifSubscription = scanner.nextLine();

        String tariff;

        int hourlyRate = switch (vehicleType) {
            case "OSOBOWY" -> {
                tariff = "OSOBOWY";
                yield 400;
            }
            case "DOSTAWCZY" -> {
                tariff = "DOSTAWCZY";
                yield 700;
            }
            case "MOTOCYKL" -> {
                tariff = "MOTOCYKL";
                yield 200;
            }
            default -> {
                System.out.println(errorMessage);
                tariff = "KARA";
                yield 1000;
            }
        };

        int hours = exitTime - enterTime;
        int parkingFee = hours * hourlyRate;

        parkingFee = ifSubscription.equalsIgnoreCase("TAK") ? parkingFee / 2 : parkingFee;
        parkingFee = hours > 5 ? parkingFee * 90 / 100 : parkingFee;

        int pln = parkingFee / 100;
        int cent = parkingFee % 100;

        String invoice = """
                -------------------------
                       PARAGON
                -------------------------
                Typ pojazdu: %s
                Liczba godzin: %d
                Taryfa: %s
                Stawka godzinowa: %d zł
                
                KWOTA DO ZAPŁATY: %d,%02d zł
                -------------------------
                """;

        System.out.printf(
                invoice,
                vehicleType,
                hours,
                tariff,
                hourlyRate / 100,
                pln,
                cent
        );

        scanner.close();
    }
}
