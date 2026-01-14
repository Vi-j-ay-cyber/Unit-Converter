package converter;

import java.util.Scanner;

public class WeightConverter {
    public static void convert(Scanner sc) {

        System.out.println("\n--- Weight Conversion ---");
        System.out.println("1. Milligram");
        System.out.println("2. Gram");
        System.out.println("3. Kilogram");
        System.out.println("4. Ounce");
        System.out.println("5. Pound");

        System.out.print("From unit: ");
        int from = sc.nextInt();

        System.out.print("To unit: ");
        int to = sc.nextInt();

        System.out.print("Enter value: ");
        double value = sc.nextDouble();

        double grams = toGrams(value, from);
        double result = fromGrams(grams, to);

        System.out.println("Converted value: " + result);
    }

    private static double fromGrams(double value, int unit) {
        switch (unit) {
            case 1:
                return value / 1000;       // mg
            case 2:
                return value;              // g
            case 3:
                return value * 1000;       // kg
            case 4:
                return value * 28.3495;    // ounce
            case 5:
                return value * 453.592;    // pound
            default:
                throw new IllegalArgumentException("Invalid unit");
        }
    }

    private static double toGrams(double grams, int unit) {
        switch (unit) {
            case 1:
                return grams * 1000;
            case 2:
                return grams;
            case 3:
                return grams / 1000;
            case 4:
                return grams / 28.3495;
            case 5:
                return grams / 453.592;
            default:
                throw new IllegalArgumentException("Invalid unit");
        }
    }
}
