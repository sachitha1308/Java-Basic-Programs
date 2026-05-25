import java.lang.System;
import java.util.Scanner;

class array3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int size = scan.nextInt();
        System.out.println("size of the array:" + size);
        int[] num = new int[size];
        for (int i = 1; i <= size - 1; i++) {
            num[i] = scan.nextInt();
        }
        int mid = size /2;
        System.out.println("mid element" + mid);
        scan.close();
    }
}