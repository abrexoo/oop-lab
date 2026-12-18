import java.util.Scanner;

public class number {
    static int average;

    public static void average(int[] arr) {
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            sum += arr[i];
        }
        int average = sum / 5;
        System.out.println("the average of the number in the array is:" + average);
    }

    public static void counter(int avg, int[] a) {
        int counter = 0;
        for (int num : a) {
            if (num > avg) {
                counter++;
            }

        }
        System.out.println("the amount of numbers which are grester than the averaage is: " + counter);
    }

    public static void main(String[] args) {
        Scanner cin = new Scanner(System.in);
        System.out.println("Enter five numbers to operante on:");
        int[] ar = new int[5];
        for (int i = 0; i < 5; i++) {
            ar[i] = cin.nextInt();
        }

        for (int num : ar) {
            System.out.println(num);
        }

        average(ar);
        counter(average, ar);

    }
}
