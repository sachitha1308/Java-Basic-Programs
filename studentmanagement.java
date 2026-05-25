import java.util.*;

class Student {
    int id;
    String name;
    double marks;

    Student(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }
}

public class studentmanagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();

        while (true) {
            System.out.println("\n1.Add 2.View 3.Search 4.Delete 5.Exit");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Marks: ");
                    double marks = sc.nextDouble();

                    list.add(new Student(id, name, marks));
                    System.out.println("Student Added!");
                    break;

                case 2:
                    for (Student s : list) {
                        System.out.println(s.id + " " + s.name + " " + s.marks);
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    int searchId = sc.nextInt();
                    for (Student s : list) {
                        if (s.id == searchId) {
                            System.out.println(s.name + " " + s.marks);
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int delId = sc.nextInt();
                    list.removeIf(s -> s.id == delId);
                    System.out.println("Deleted!");
                    break;

                case 5:
                    System.exit(0);
            }
        }
    }
}