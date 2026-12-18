import java.util.Scanner;

public class Register {
    private String firstname;
    private String lastname;
    private String department;
    private String id;
    private int age;
    private String sex;
    private double gpa;

    private static int numberOfStudents = 0;

    public static int getnumberOfStudents() {
        return numberOfStudents;
    }

    public Register(String firstname, String lastname, String department, String id, int age, String sex, double gpa) {
        this.firstname = firstname;
        this.lastname = lastname;
        this.department = department;
        this.id = id;
        this.age = age;
        this.sex = sex;
        this.gpa = gpa;
        numberOfStudents++;
    }

    public void display() {
        System.out
                .println(firstname + " " + lastname + " " + department + " " + id + " " + age + " " + sex + " " + gpa);
    }

    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        System.out.println("Enter the number of students to register: ");
        int n = cin.nextInt();

        Register[] student = new Register[n];
        for (int i = 0; i < n; i++) {
            System.out.println("Enter first name of student: ");
            String firstname = cin.nextLine();

            System.out.println("Enter last name of student: ");
            String lastname = cin.nextLine();

            System.out.println("Enter department of student: ");
            String department = cin.nextLine();

            System.out.println("Enter id of student: ");
            String id = cin.nextLine();

            System.out.println("Enter age of student: ");
            int age = cin.nextInt();
            cin.nextLine();

            System.out.println("Enter sex of student: ");
            String sex = cin.nextLine();

            System.out.println("Enter gpa of student: ");
            double gpa = cin.nextDouble();
            cin.nextLine();
            student[i] = new Register(firstname, lastname, department, id, age, sex, gpa);
        }
        System.out.println("----------------------------------------------");
        System.out.println("FirstName LastName DEpartment Id Age Sex Gpa");
        for (Register s : student) {
            s.display();
        }
        System.out.println("----------------------------------------------");
    }
}
