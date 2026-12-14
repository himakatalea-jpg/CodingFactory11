package gr.aueb.cf.ch3;

import java.util.Scanner;

/**
 * Distributes project work hours evenly among employees.
 * Remaining hours are assigned to the project manager.
 *
 * @author thanos
 */
public class ProjectManager {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int employees = 0;
        int hoursPerEmployees = 0;
        int remainingHours = 0;

        System.out.print("δωσε συνολικες ωρες εργασιας:");
        int totalHours = sc.nextInt();

        System.out.print("δωσε αριθμο εργαζομενων:");
        employees = sc.nextInt();

        hoursPerEmployees = totalHours / employees;
        remainingHours = totalHours % employees;

        System.out.printf("καθε εργαζομενος:" + hoursPerEmployees +" ωρες. Ωρες που περισσευουν:" + remainingHours + ".");
    }
}
