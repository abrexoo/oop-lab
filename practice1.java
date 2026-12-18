import java.util.Scanner;

public class Practice1 {

    // public static double area(int r){
    // double a = Math.PI*(r*r);
    // return a;
    // }

    // public static double cir(int r){
    // double c = 2*Math.PI*r;
    // return c;
    // }

    // public static void main(String[] args){
    // Scanner cin = new Scanner(System.in);

    // System.out.println("Enter the radius of the circle to calculate the area and
    // the circumference:");
    // int radius = cin.nextInt();

    // System.out.println("The area of the circle is: " + area(radius));
    // System.out.println("The circumference of the circle is: " + cir(radius));

    // }

    // public static void main(String[] args) {
    // Scanner cin = new Scanner(System.in);

    // System.out.print("Enter 3 numbers so I can calculate their sum, average and
    // identify which is the maximum: ");

    // int[] nums = new int[3];
    // for (int i = 0; i < 3; i++) {
    // nums[i] = cin.nextInt();
    // }

    // for (int n : nums) {
    // System.out.print(n + " ");
    // }
    // }

    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);

        System.out.println("Enter numbers you want to do the operation on: ");

        int[] arr = new int[4];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = cin.nextInt();
        }

        System.out.println("The numbers that you have entered are: ");
        for (int num : arr) {
            System.out.print(num + " ");
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 1; j <= arr.length; j++) {
                if (arr[i] + arr[j] == 4) {
                    System.out.println("The numbers with sum 4 are " + arr[i] + " and " + arr[j]);
                }
            }
        }
    }
}