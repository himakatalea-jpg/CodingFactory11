package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Calculates taxi fare.
 * Base fare: 3€ (300 cents) + 0.74€ (74 cents) per km.
 * All calculations in cents (int) to avoid decimals.
 *
 * @author thanos
 */
public class TaxiFareCalculator {
    public static void main(String[] args) {
        final int baseFare = 300;
        final int taxiRate = 74;
        Scanner sc = new Scanner(System.in);
        int cent = 0;
        int euros = 0;
        int totalCent = 0;
        int km = 0;

        System.out.print("δώσε απόσταση σε χιλιόμετρα:");
        km = sc.nextInt();

        totalCent = baseFare + (taxiRate * km);
        euros = totalCent / 100;
        cent = totalCent % 100;

        System.out.println("κόστος:" +  euros + " ευρώ και " + cent + " λέπτα ");
    }
}
