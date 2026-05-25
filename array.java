import java.lang.System;
import java.util.Scanner;

class array {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int score[] = new int[5];
        score[0] = scan.nextInt();
        score[1] = scan.nextInt();
        score[2] = scan.nextInt();
        score[3] = scan.nextInt();
        score[4] = scan.nextInt();
        int sum = (score[1] + score[2] + score[3] + score[4] + score[0]);
        System.out.println("sum of the array:" + sum);
        scan.close();
    }
}