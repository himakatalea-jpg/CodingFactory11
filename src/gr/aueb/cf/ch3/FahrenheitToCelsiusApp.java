package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Μετατρέπει βαθμούς Fahrenheit σε βαθμούς
 * Κελσίου σε τιμές που δίνει ο χρήστης από
 * την κονσόλα (stdin).
 */
public class FahrenheitToCelsiusApp {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);

        int fahrenheit = 0;
        int celsius = 0;

        System.out.print("please insert degrees Fahrenheit: ");
        fahrenheit = sc.nextInt();
        celsius = 5 * (fahrenheit - 32) / 9;

        System.out.printf("%d\u2109 = %d\u2103\n ", fahrenheit , celsius);
    }
}
