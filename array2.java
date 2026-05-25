import java.lang.System;
import java.util.Scanner;

class array2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] num = new int[9];
        for (int i = 0; i <= 9; i++) {
            num[i] = scan.nextInt();
        }
        for (int j = 0; j <= 10; j++) {
            System.out.println(num[j]);
        }
        scan.close();
    }
}
