import java.lang.System;
import java.util.Scanner;

class sum {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] mark = new int[5];
        for (int i = 0; i <= 4; i++) {
            mark[i] = scan.nextInt();
        }
        for (int j = 0; j <= 4; j++) {
            System.out.println(mark[j]);
        }

        scan.close();

    }
}