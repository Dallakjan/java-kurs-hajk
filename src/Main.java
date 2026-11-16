import java.time.Year;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 1
        System.out.println("Podaj imię");
        String firstName = scanner.nextLine().strip();
        System.out.println("Podaj nazwisko");
        String lastName = scanner.nextLine().strip();
        System.out.println("Podaj email");
        String email = scanner.nextLine().strip();
        System.out.println("Podaj rok urodzenia");
        String birthYear = scanner.nextLine().strip();
        System.out.println("Podaj stawkę godzinową w groszach");
        int hourlyWage = Integer.parseInt(scanner.nextLine().strip());
        System.out.println("Liczba przepracowanych godzin");
        int workedHours = Integer.parseInt(scanner.nextLine().strip());

        // 2
        String initial = firstName.charAt(0) + "." + lastName.charAt(0) + ".";
        System.out.println("Inicjaly " + initial);
        String login = (firstName.charAt(0) + lastName).toLowerCase();
        System.out.println("Login " + login);
        int atIndex = email.indexOf("@");
        String maskedEmail = email.substring(0, 2) + email.substring(atIndex);
        System.out.println("MaskedEmail " + maskedEmail);

        // 3
        int age = Year.now().getValue() - Integer.parseInt(birthYear);
        System.out.println("Wiek " + age);
        int salary = hourlyWage * workedHours;
        System.out.println("Wynagrodzenie " + salary / 100 + "zl");

        // 4

        int PLN = salary / 100;
        int cent = salary % 100;

        String identifier = """
                +--------------------------------+
                ID pracownika - %s
                Kwota - %d %02d zł
                +--------------------------------+
                """.formatted(
                login,
                PLN,
                cent
        );

        System.out.println(identifier);

        // 5
        System.out.println(email.contains("@"));
        System.out.println(lastName == lastName.toUpperCase());
        System.out.println(lastName.equalsIgnoreCase(lastName.toUpperCase()));
    }
}