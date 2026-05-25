
import java.util.Scanner;

class divisible {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        int num = scan.nextInt();
        System.out.println("number:" + num);
        if (num % 2==0) {  
            System.out.println("even");
        } else {
            System.out.println("odd");
        }
        scan.close();
    }
}