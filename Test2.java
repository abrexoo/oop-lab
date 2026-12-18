// public class Test{ // test is a class name ; all classes need to begin with uppercase
//     public static void ain(string[] arg){
//         system.out.println("Hello world1")
//     }
// }
// //if we have many classes only one of them have to be public

import javax.swing.JOptionPane;
import java.util.Date;

public class Test2 {

    public Test2(int r) {
        radius = r;
    }

    private int radius;

    private double getArea(int r) {
        double area = 2 * 3.14 * r * r;
        return area;
    }

    private int changeRadius(int newr) {
        radius = newr;
        return radius;
    }

    public static void main(String[] args) {

        Test2 c1 = new Test2(2);

        System.out.println("the radius of c1 is " + c1.radius);
        System.out.println("the area of c1 is " + c1.getArea(c1.radius));

        c1.changeRadius(3);
        System.out.println("the area of c1 is " + c1.getArea(c1.radius));

        // String n = JOptionPane.showInputDialog("Enter any number and i will give you
        // the cube root:");
        // double m = Double.parseDouble(n);
        // double c = m * m * m;
        // JOptionPane.showMessageDialog(null, c);
    }
}