package gr.aueb.cf.ch1;

import java.util.Scanner;

public class MenuApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choise = 0;
        do {

            System.out.println("Επίλεξε μια απο τις παρακάτω επιλογές: ");
            System.out.println("1.Εισαγωγή");
            System.out.println("2. Διαγραφή");
            System.out.println("3. Αναζήτηση");
            System.out.println("4. Ενημέρωση");
            System.out.println("5. Έξοδος");
        }
        while (choise == 5);
        choise = sc.nextInt();

        System.out.printf("Δώστε αριθμό επιλογής:",choise);
    }
}
