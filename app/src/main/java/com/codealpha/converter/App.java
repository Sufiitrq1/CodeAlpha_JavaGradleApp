package com.codealpha.converter;

public class App {
    public static void main(String[] args) {
        if (args.length < 2) {
            System.out.println("Usage: <command> <value>");
            System.out.println("Commands: km-to-miles, c-to-f");
            return;
        }
        String command = args[0];
        double value = Double.parseDouble(args[1]);

        switch (command) {
            case "km-to-miles":
                System.out.printf("%.2f km = %.2f miles%n", value, UnitConverter.kmToMiles(value));
                break;
            case "c-to-f":
                System.out.printf("%.2f C = %.2f F%n", value, UnitConverter.celsiusToFahrenheit(value));
                break;
            default:
                System.out.println("Unknown command: " + command);
        }
    }
}