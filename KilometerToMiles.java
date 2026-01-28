package demo;
import java.util.Scanner;
public class KilometerToMiles {
public static void main(String[] args) {
double kilometers, miles;
double conversionFactor = 1.609344;
System.out.print("Enter distance value in kilometer: ");
Scanner input = new Scanner(System.in);
kilometers = input.nextDouble();
miles = kilometers / conversionFactor;
System.out.println("The distance in Miles: " + miles);
}
}
