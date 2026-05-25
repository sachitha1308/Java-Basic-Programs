import java.util.*;

public class Student {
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
                    for (Student s : list) {
                        System.out.println(s.ID + " " + s.name + " " + s.mark);

                    }
                    break;

                case 3:
                    System.out.println("Enter ID to search:");
                    int searchID = scan.nextInt();
                    boolean found = false;
                    for (Student s : list) {
                        if (s.ID == searchID)
                         {
                            System.out.println(s.name + " " + s.ID);
                            found = true;
                        } 
                    }
                        if(!found)
                         {
                            System.out.println("ID not found");
                        }
                    
                    break;

                case 4:
                    System.out.println("Enter ID to delete:");
                    int delID = scan.nextInt();
                    list.removeIf(s1 -> s1.ID == delID);
                            System.out.println("Deleted!");
                
                    
                    break;

                case 5:
                    System.exit(0);

            }
        }
    }
}