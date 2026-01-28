package demo;

import java.util.Scanner;

class FahrenheitToCelsius {

    double celsius(double f) {
        return (f - 32) * 5 / 9;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Fahrenheit temperature: ");
        double a = sc.nextDouble();

        FahrenheitToCelsius fah = new FahrenheitToCelsius();
        double result = fah.celsius(a);

        System.out.println("Celsius temperature is = " + result);
        sc.close();
    }
}
