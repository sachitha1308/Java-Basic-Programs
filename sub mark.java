import java.lang.Scanner;
import java.util.Scanner;
class sub mark{
    public static void main(String args[]){
        Scanner scan = new Scanner(System.in);
        int mark 1 = scan.nextInt();
        int mark 2 = scan.nextInt();
        int mark 3 = scan.nextInt();
        int mark 4 = scan.nextInt();
        int mark 5 = scan.nextInt();
        float avg = (mark 1+mark 2+mark 3+mark 4+mark 5)%5;
        System.out.println("aversge mark obtained:"+avg);
        if(avg<35){
            System.out.println("additinal class is requried")

        }
        else{
            System.out.println("you are goog to go");

        }
        scan.close

    }
}