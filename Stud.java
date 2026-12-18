public class Stud {

    String idno;
    String name;
    int age;
    double cgpa;

    static int numberOfStudents = 0;

    public Stud() {
        numberOfStudents++;
    }

    public Stud(String idno, String name, int age, double cgpa) {
        this.idno = idno;
        this.name = name;
        this.age = age;
        this.cgpa = cgpa;
        numberOfStudents++;
    }

    public String getidno() {
        return idno;
    }

    public void setidno(String idno) {
        this.idno = idno;
    }

    public String getname() {
        return name;
    }

    public void setname(String name) {
        this.name = name;
    }

    public int getage() {
        return age;
    }

    public void setage(int age) {
        this.age = age;
    }

    public double getcgpa() {
        return cgpa;
    }

    public void setcgpa(double cgpa) {
        this.cgpa = cgpa;
    }

    public static int getnumberOfStudents() {
        return numberOfStudents;
    }

    public void studentInformation() {
        System.out.println("---student information for student " + name + "---");
        System.out.println("Student ID: " + idno);
        System.out.println("Student name: " + name);
        System.out.println("student age: " + age);
        System.out.println("Student CGPA: " + cgpa);
    }

    public static void main(String[] args) {
        Stud student1 = new Stud("bdu101", "Abebe", 20, 3.7);
        Stud student2 = new Stud("bdu102", "Kebede", 21, 3.7);
        student1.studentInformation();
        student2.studentInformation();
        System.out.println("The number of students are " + Stud.getnumberOfStudents());
    }
}

// public class Student {
// // Instance variables
// private String idno;
// private String name;
// private int age;
// private double cgpa;

// // Static data field to keep track of total students created
// private static int numberOfStudents = 0;

// // 1. Default Constructor
// public Student() {
// this.idno = "Unknown";
// this.name = "Unknown";
// this.age = 0;
// this.cgpa = 0.0;
// numberOfStudents++; // Increment static counter
// }

// // 2. Parameterized Constructor (All fields)
// public Student(String idno, String name, int age, double cgpa) {
// this.idno = idno;
// this.name = name;
// this.age = age;
// this.cgpa = cgpa;
// numberOfStudents++; // Increment static counter
// }

// // 3. Parameterized Constructor (Partial fields - e.g., ID and Name)
// public Student(String idno, String name) {
// this.idno = idno;
// this.name = name;
// this.age = 18; // Default age
// this.cgpa = 0.0;
// numberOfStudents++; // Increment static counter
// }

// // --- Getters and Setters ---
// public String getIdno() {
// return idno;
// }

// public void setIdno(String idno) {
// this.idno = idno;
// }

// public String getName() {
// return name;
// }

// public void setName(String name) {
// this.name = name;
// }

// public int getAge() {
// return age;
// }

// public void setAge(int age) {
// this.age = age;
// }

// public double getCgpa() {
// return cgpa;
// }

// public void setCgpa(double cgpa) {
// this.cgpa = cgpa;
// }

// // Static getter for numberOfStudents
// public static int getNumberOfStudents() {
// return numberOfStudents;
// }

// // --- Other Methods ---

// // Method to display student information
// public void displayInformation() {
// System.out.println("--- Student Information ---");
// System.out.println("ID No: " + idno);
// System.out.println("Name: " + name);
// System.out.println("Age: " + age);
// System.out.println("CGPA: " + cgpa);
// }

// // Method to print grade report / academic standing based on CGPA
// public void printGradeReport() {
// System.out.println("--- Grade Report for " + name + " ---");
// System.out.println("CGPA: " + cgpa);
// if (cgpa >= 3.75) {
// System.out.println("Academic Standing: First Class with Distinction");
// } else if (cgpa >= 3.0) {
// System.out.println("Academic Standing: First Class");
// } else if (cgpa >= 2.0) {
// System.out.println("Academic Standing: Good Standing");
// } else {
// System.out.println("Academic Standing: Needs Improvement (Probation)");
// }
// System.out.println("----------------------------------------\n");
// }

// // --- Main Method ---
// public static void main(String[] args) {
// // Creating student objects using DIFFERENT constructors

// // 1. Using the full parameterized constructor
// Student student1 = new Student("S101", "Alice Smith", 20, 3.85);

// // 2. Using the partial constructor
// Student student2 = new Student("S102", "Bob Jones");

// // 3. Using the default constructor
// Student student3 = new Student();
// student3.setIdno("S103");
// student3.setName("Charlie Brown");
// student3.setAge(21);
// student3.setCgpa(2.65); // Setting data using setters

// // Accessing data fields and methods for student1
// student1.displayInformation();
// student1.printGradeReport();

// // Accessing data fields and methods for student2
// student2.displayInformation();
// student2.printGradeReport();

// // Accessing data fields and methods for student3
// student3.displayInformation();
// student3.printGradeReport();

// // Accessing the static data field
// System.out.println("Total Number of Students Created: " +
// Student.getNumberOfStudents());
// }
// }