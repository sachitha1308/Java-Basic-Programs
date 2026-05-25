import java.lang.System;
import java.util.Scanner;

class score {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        int mark = scan.nextInt();
        System.out.println("score:" + mark);
        if (mark < 35) {
            System.out.println("i can get video game");
        } else if (mark < 60) {
            System.out.println("i can get I phone");
        } else if (mark < 90) {
            System.out.println("i can get macbook pro");
        } else {
            System.out.println("invalid number");
        }
        scan.close();

    }

}