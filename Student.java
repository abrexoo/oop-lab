public class Student {

    private int id;
    private String name;
    private int age;
    private double cgpa;

    static int numberOfStudents = 0;

    public Student() {
        numberOfStudents++;
    }

    public Student(int id, String name, int age, double cgpa) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.cgpa = cgpa;
        numberOfStudents++;
    }

    public Student(int id, String name, int age) {
        this.id = id;
        this.name = name;
        this.age = age;
        numberOfStudents++;
    }

    public Student(int id, String name) {
        this.id = id;
        this.name = name;
        numberOfStudents++;
    }

    public Student(int id) {
        this.id = id;
        numberOfStudents++;
    }
}
