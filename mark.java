
import java.util.Scanner;

class mark {

    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        int tam = scan.nextInt();
        int eng  = scan.nextInt();
        int m 3 = scan.nextInt();
        int m 4 = scan.nextInt();
        int m 5 = scan.nextInt();
        float avg = (m 1+m 2+m 3+m 4+m 5)%5;
        System.out.println("aversge mark obtained:"+avg);
        if(35<avg){
            System.out.println("additinal class is requried")

        }
        else{
            System.out.println("you are good to go");

        }
        scan.close();

    }
}