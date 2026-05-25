import java.util.*;

class Student {
    int ID;
    String name;
    double mark;

    Student(
            int ID, String name,
            double mark) {
        this.ID = ID;
        this.name = name;
        this.mark = mark;
    }
}

public class Studentsystem {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();
        while (true) {
            System.out.println("\n1.ADD\n2.VIEW\n3.SEARCH\n4.DELETE\n5.EXIT");
            int choice = scan.nextInt();
            switch (choice) {
                case 1:
                    System.out.print("enter ID:");
                    int ID = scan.nextInt();
                    scan.nextLine();

                    System.out.print("enter name:");
                    String name = scan.nextLine();

                    System.out.print("enter mark:");
                    double mark = scan.nextDouble();

                    Student s = new Student(ID, name, mark);
                    list.add(s);
                    System.out.println("ADDED!");
                    break;

                case 2:
                    for (Student s1 : list) {
                        System.out.println("ID: " + s1.ID + ", Name: " + s1.name + ", Mark: " + s1.mark);

                    }
                    break;

                case 3:
                    System.out.println("Enter ID to search:");
                    int searchID = scan.nextInt();
                    boolean found = false;
                    for (Student s1 : list) {
                        if (s1.ID == searchID) {
                            System.out.println(s1.name + " " + s1.ID);
                            found = true;
                        }
                    }
                    if (!found) {
                        System.out.println("ID not found");
                    }

                    break;

                case 4:
                    System.out.println("Enter ID to delete:");
                    int delID = scan.nextInt();
                    boolean removed = list.removeIf(s1 -> s1.ID == delID);

if (removed) {
    System.out.println("Deleted!");
} else {
    System.out.println("ID not found");
}
                    break;

                case 5:
                    System.exit(0);

            }
        }
    }
}