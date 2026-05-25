import java.lang.System;
import java.util.Scanner;

class table {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        System.out.println("entered table:" + num);
        for (int i = 1; i <= 10; i++) {
            int table = i * num;

        System.out.println(i + "*" + num + "=" + table);
        }

        scan.close();
    }
}
