import java.util.*;

class Student {
    int id;
    String name;
    int age;
Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
    }
void display() {
        System.out.println("ID: " + id + " Name: " + name + " Age: " + age);
    }
}

public class StudentManagement {
    public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n1.Add Student");
            System.out.println("2.View Students");
            System.out.println("3.Search Student");
            System.out.println("4.Delete Student");
            System.out.println("5.Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Age: ");
                    int age = sc.nextInt();

                    list.add(new Student(id, name, age));
                    System.out.println("Student Added!");
                    break;

                case 2:
                    for (Student s : list) {
                        s.display();
                    }
                    break;

                case 3:
                    System.out.print("Enter ID to search: ");
                    int sid = sc.nextInt();
                    for (Student s : list) {
                        if (s.id == sid) {
                            s.display();
                        }
                    }
                    break;

                case 4:
                    System.out.print("Enter ID to delete: ");
                    int did = sc.nextInt();
                    list.removeIf(s -> s.id == did);
                    System.out.println("Student Deleted!");
                    break;

                case 5:
                    System.out.println("Program Ended");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while (choice != 5);
    }
}