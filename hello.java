import java.lang.System;
import java.util.Scanner;

class hello {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        int income = scan.nextInt();
        System.out.println("income:" + income);
        if (income >= 7000) {
            System.out.println("scholarship is available");

        } else {
            System.out.println("scholatrship is not available");
        }
        scan.close();
    }
}
