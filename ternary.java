import java.lang.System;
import java.util.Scanner;

class ternary {
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        System.out.println("enter the num 1:");
        int num 1  = scan.nextInt();
        System.out.println("enter the num 2:");
        int num 2 = scan.nextInt();
        String result 1  = num1>num2?greater:smaller;
        System.out.println(result 1);
        String result 2 = num1<num2?greater:smaller;
        System.out.println(result 2);
        scan.close();
    }
}