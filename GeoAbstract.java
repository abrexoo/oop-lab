public abstract class GeoAbstract {
    private String color;

    protected GeoAbstract(String color) {
        this.color = color;
    }

    public String getcolor() {
        return color;
    }

    public abstract double getarea();

    public abstract void displayinfo();

}

class Circles extends GeoAbstract {
    private double radius;

    public Circles(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    public double getarea() {
        return Math.PI * radius * radius;
    }

    public void displayinfo() {
        System.out.println("the radius: %.2f%n " + this.radius);
        System.out.println("the area: %.2f%n " + this.getarea());
        System.out.println("circle color: " + this.getcolor());
    }

}

class Rectangles extends GeoAbstract {
    private double width;
    private double height;

    public Rectangles(String color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    public double getarea() {
        return width * height;
    }

    public void displayinfo() {
        System.out.println("rectangle width: %.2f%n " + this.width);
        System.out.println("rectangle height: %.2f%n " + this.height);
        System.out.println("rectangle area: %.2f%n " + this.getarea());
        System.out.println("rectangle color: " + this.getcolor());
    }
}

class test1 {
    public static void main(String[] args) {
        Rectangles r1 = new Rectangles("red", 2, 3);
        r1.displayinfo();

        System.out.println();

        Circles c1 = new Circles("yellow", 3);
        c1.displayinfo();
    }
}