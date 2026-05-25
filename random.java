import java.lang.System;
import java.util.Scanner;

class random {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = 0;
        while (num != 5) {
            int number = scan.nextInt();
            System.out.println("number:" + number);

        }
        scan.close();
    }
}