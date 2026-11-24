
import java.util.Arrays;
import java.util.Scanner;

public class Sensor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int sum = 0;
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        double average = 0;
        int readingsAboveAverage = 0;
        double median = 0;

        System.out.println("Podaj liczbę odczytów");
        int readingCount = scanner.nextInt();

        if (readingCount <= 0) {
            System.out.println("Liczba odczytów musi być większa od zera.");
            scanner.close();
            return;
        }

        int[] readings = new int[readingCount];

        for (int i = 0; i < readingCount; i++) {
            System.out.println("Podaj wartość");
            readings[i] = scanner.nextInt();
        }

        for (int i = 0; i < readingCount; i++) {
            sum += readings[i];

            if (readings[i] < min) {
                min = readings[i];
            }

            if (readings[i] > max) {
                max = readings[i];
            }
        }

        average = (double) sum / readingCount;

        for (int reading : readings) {
            if (reading > average) {
                readingsAboveAverage++;
            }
        }

        double roundedAverage = Math.round(average * 100.0) / 100.0;

        System.out.println("Suma: " + sum);
        System.out.println("Minimum: " + min);
        System.out.println("Maksimum: " + max);
        System.out.println("Średnia: " + roundedAverage);
        System.out.println("Odczyty powyżej średniej: " + readingsAboveAverage);

        int[] readingsCopy = Arrays.copyOf(readings, readingCount);
        Arrays.sort(readingsCopy);

        if (readingCount % 2 == 1) {
            median = readingsCopy[readingCount / 2];
        } else {
            int middleLeft = readingsCopy[(readingCount / 2) - 1];
            int middleRight = readingsCopy[readingCount / 2];

            median = (middleLeft + middleRight) / 2.0;
        }

        System.out.println("Oryginalna tablica: " + Arrays.toString(readings));
        System.out.println("Kopia posortowana: " + Arrays.toString(readingsCopy));
        System.out.println("Mediana: " + median);

        int[] readingsReference = readings;

        readingsReference[0] = 1;

        System.out.println("Tablica przez referencję: " + Arrays.toString(readingsReference));
        System.out.println("Oryginalna tablica: " + Arrays.toString(readings));
        System.out.println("Czy tablice są tą samą referencją? " + (readingsReference == readings));

        int[][] warehouseReadings = {
                {1, 2, 3, 4},
                {5, 6, 7, 8},
                {9, 10, 11, 12}
        };

        double[] warehouseAverages = new double[3];

        for (int i = 0; i < warehouseReadings.length; i++) {
            int warehouseSum = 0;

            for (int j = 0; j < warehouseReadings[i].length; j++) {
                warehouseSum += warehouseReadings[i][j];
            }

            warehouseAverages[i] = (double) warehouseSum / warehouseReadings[i].length;
        }

        System.out.println("Średnie hal: " + Arrays.toString(warehouseAverages));

        double highestWarehouseAverage = Double.NEGATIVE_INFINITY;
        int highestAverageWarehouse = 0;

        for (int i = 0; i < warehouseAverages.length; i++) {
            if (warehouseAverages[i] > highestWarehouseAverage) {
                highestWarehouseAverage = warehouseAverages[i];
                highestAverageWarehouse = i + 1;
            }
        }

        System.out.println("Hala z najwyższą średnią: " + highestAverageWarehouse);
        System.out.println("Najwyższa średnia: " + highestWarehouseAverage);

        scanner.close();
    }
}
