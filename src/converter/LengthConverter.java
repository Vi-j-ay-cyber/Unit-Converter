package converter;
import java.util.Scanner;

import java.util.Scanner;



public class LengthConverter {
    public static void convert(Scanner sc) {
        System.out.println("Length conversion..");
        System.out.println("1.Millimeter");
        System.out.println("2.Centimeter");
        System.out.println("3.Meter");
        System.out.println("4.Kilometer");
        System.out.println("From Unit:");

        int from = sc.nextInt();
        System.out.println("To Unit:");
        int to = sc.nextInt();
        System.out.println("Enter Value:");
        double value = sc.nextDouble();
        double meters = toMeters(value, from);
        double result = fromMeters(meters, to);
        System.out.println("Converted Successfully!" + result);


    }

    private static double toMeters(double value, int unit) {



        switch (unit) {
            case 1:
                return value/1000;
            case 2:
                return value/100;
            case 3:
                return value;
            case 4:
                return value*1000;
            default: throw new IllegalArgumentException("Invalid unit");
        }
    }
    private static double fromMeters(double value, int unit){
        switch (unit){
            case 1:
                return value*1000;
            case 2:
                return value*100;
            case 3:
                return value;
            case 4:
                return value/1000;
            default: throw new IllegalArgumentException("Invalid unit");
        }
    }
}