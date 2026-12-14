package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Διαβάζει τρεις ακέραιους αριθμούς που αναπαριστούν
 * ημέρα, μήνα, έτος και εμφανίζει σε μορφή ΗΗ/ΜΜ/ΕΕ.
 * Π.χ., αν δώσουμε 5 12 2022 θα εμφανίσει 05/12/22.
 */
public class DateApp  {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int day = 0;
        int month = 0;
        int year = 0;
        int formattedYear = 0;

        System.out.print("please insert 3 integers for day , month, year: ");
        day = sc.nextInt();
        month = sc.nextInt();
        year = sc.nextInt();
        formattedYear = year % 100;

        System.out.printf("%02d/%02d/%2d\n" , day, month , formattedYear);
    }
}
