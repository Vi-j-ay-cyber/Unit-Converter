package converter;
import java.util.Scanner;



public class TemperatureConverter {
    public static void convert(Scanner sc)
    {
        System.out.println("\n Temperature Conversion...");
        System.out.println("1.Celsius");
        System.out.println("2.Fahrenheit");
        System.out.println("3.Kelvin");
        int from = sc.nextInt();
        System.out.println("To Unit:");
        int to = sc.nextInt();
        System.out.println("Enter Value:");
        double value = sc.nextDouble();

        double result = convertTemperature(value,from, to);
        System.out.println("Converted Successfully!" + result);

    }

    private static double convertTemperature(double value, int from, int to) {
        if (from == to) return value;

        // Convert to Celsius first
        double celsius;
        switch (from) {
            case 1: celsius = value; break;
            case 2: celsius = (value - 32) * 5 / 9; break;
            case 3: celsius = value - 273.15; break;
            default: throw new IllegalArgumentException("Invalid unit");
        }
        switch (to) {
            case 1: return celsius;
            case 2: return (celsius * 9 / 5) + 32;
            case 3: return celsius + 273.15;
            default: throw new IllegalArgumentException("Invalid unit");
        }
    }

}
