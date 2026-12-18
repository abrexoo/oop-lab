import java.util.Date;

public class GeometricObjects {
    private String color;
    private Date dateCreated;

    public GeometricObjects(String color) {
        this.color = color;
        dateCreated = new Date();
    }

    public void displayinfo() {
        System.out.println("Color: " + color);
        System.out.println("Date Created: " + getdate());
    }

    public String getcolor() {
        return color;
    }

    public Date getdate() {
        return dateCreated;
    }
}

class Circle extends GeometricObjects {
    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    private double radius;

    public double getdiameter() {
        return 2 * radius;
    }

    public double getarea() {
        return Math.PI * radius * radius;
    }

    public double getcircumference() {
        return 2 * Math.PI * radius;
    }

    public void displayinfo() {
        System.out.println("Color: " + getcolor());
        System.out.println("C-Diameter:" + getdiameter());
        System.out.println("C-Area:" + getarea());
        System.out.println("C-Circumference:" + getcircumference());
    }

}

class Rectangle extends GeometricObjects {
    public Rectangle(String color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    private double width;
    private double height;

    public double getarea() {
        return width * height;
    }

    public double getperimeter() {
        return 2 * (width + height);
    }

    public void displayinfo() {
        System.out.println("Color: " + getcolor());
        System.out.println("Date: " + getdate());
        System.out.println("R-Area: %.2f%n" + getarea());
        System.out.println("R-Perimeter:" + getperimeter());
    }
}

class Test {
    public static void main(String[] args) {
        GeometricObjects G1 = new GeometricObjects("red");
        G1.displayinfo();

        Circle C1 = new Circle("green", 4);
        C1.displayinfo();

        Rectangle r1 = new Rectangle("yellow", 10, 5);
        r1.displayinfo();
    }
}