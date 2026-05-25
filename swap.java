class swap {
    public static void main(String args[]) {
        int a = 30;
        int b = 40;
        int c = 50;
        System.out.println("before swappimg the number:");
        System.out.println("a is:" + a);
        System.out.println("b is:" + b);
        System.out.println("c is:" + c);

        a = a + b + c;
        c = a - b - c;
        b = b + c;
        a = b - c;
        System.out.println("after swapping the number:");
        System.out.println("a is:" + a);
        System.out.println("b is:" + b);
        System.out.println("c is:" + c);

    }
}