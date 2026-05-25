import java.util.Scanner;

class pattern {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);
        System.out.print("enter number:");
        int n = scan.nextInt();
        for (int i = 1; i <= n; i++) {
            for (int s = i; s <= n; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
        for (int i = n-1; i >= 1; i--) {
            for (int s = i; s <= n; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}