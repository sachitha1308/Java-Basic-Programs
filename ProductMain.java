import java.util.Scanner;

class Product {
    static String name;
    static int price;
    static int quantity;

    // Default Constructor
    public Product() {
        System.out.println("Welcome to Product Management System");
    }

    // Constructor to Add New Product
    public Product(String n, int p, int q) {
        name = n;
        price = p;
        quantity = q;
        System.out.println("Product Added Successfully");
    }

    // Constructor to Update Price
    public Product(int newPrice) {
        price = newPrice;
        System.out.println("Updated Price: " + price);
    }

    // Constructor to Update Quantity
    public Product(int qty, char type) {
        if (type == 'A') {
            quantity += qty;
            System.out.println("Quantity Added. Updated Quantity: " + quantity);
        } else if (type == 'R') {
            quantity -= qty;
            
            System.out.println("Quantity Removed. Updated Quantity: " + quantity);
        }
    }

    // Constructor to Show Details
    public Product(char t) {
        if (t == 'S') {
            System.out.println("\n--- Product Details ---");
            System.out.println("Name: " + name);
            System.out.println("Price: " + price);
            System.out.println("Quantity: " + quantity);
        }
    }
}

class ProductMain {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);

         new Product(); // Default Constructor

        int choice;

        while (true) {

            System.out.println("\nSelect Option:");
            System.out.println("1. Add New Product");
            System.out.println("2. Update Price");
            System.out.println("3. Add Quantity");
            System.out.println("4. Remove Quantity");
            System.out.println("5. Show Product Details");
            System.out.println("6. Quit");

            System.out.print("Enter Choice: ");
            choice = scan.nextInt();

            if (choice == 1) {
                System.out.print("Enter Product Name: ");
                String n = scan.next();
                System.out.print("Enter Price: ");
                int p = scan.nextInt();
                System.out.print("Enter Quantity: ");
                int q = scan.nextInt();

                new Product(n, p, q);
            } else if (choice == 2) {
                System.out.print("Enter New Price: ");
                int newPrice = scan.nextInt();
                new Product(newPrice);
            } else if (choice == 3) {
                System.out.print("Enter Quantity to Add: ");
                int qty = scan.nextInt();
                new Product(qty, 'A');
            } else if (choice == 4) {
                System.out.print("Enter Quantity to Remove: ");
                int qty = scan.nextInt();
                new Product(qty, 'R');
            } else if (choice == 5) {
                new Product('S');
            } else if (choice == 6) {
                System.out.println("Exiting... Thank You!");
                System.exit(0);
            } else {
                System.out.println("Invalid Choice! Try Again.");
            }
        }
    }
}
