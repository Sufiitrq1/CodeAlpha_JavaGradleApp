package com.codealpha.converter;

public class UnitConverter {
    public static double kmToMiles(double km) {
        return km * 0.621371;
    }

    public static double celsiusToFahrenheit(double c) {
        return (c * 9.0 / 5.0) + 32;
    }
}