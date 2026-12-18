// public class Shape {
//     public double calculateArea() {
//         return 0;
//     }
// }

// class Circle1 extends Shape {
//     private double radius;

//     public Circle1(double radius) {
//         this.radius = radius;
//     }

//     public double calculateArea() {
//         return Math.PI * radius * radius;
//     }
// }

// class Rectangle1 extends Shape {
//     private double width;
//     private double height;

//     public Rectangle1(double width, double height) {
//         this.width = width;
//         this.height = height;
//     }

//     public double calculateArea() {
//         return width * height;
//     }
// }

// class Test1 {
//     public static void main(String[] args) {
//         Shape S1 = new Circle1(5);
//         System.out.printf("Area of Circle: %.2f%n", ((Circle1) S1).calculateArea());
//         Shape S2 = new Rectangle1(4, 6);
// System.out.printf("Area of Rectangle: %.2f%n", ((Rectangle1) S2).calculateArea());
//     }
// }

// Generic class with type parameter T
class Box<T> {
        private T value;

        public Box(T value) {
                this.value = value;
        }

        public T getValue() {
                return value;
        }

        public void setValue(T value) {
                this.value = value;
        }
}

public class General {
        // Generic method with type parameter <E>
        public static <E> void printArray(E[] elements) {
                for (E element : elements) {
                        System.out.print(element + " ");
                }
                System.out.println();
        }
}

class GeneralTest {
        public static void main(String[] args) {
                // Using the generic class with different types
                Box<Integer> intBox = new Box<>(42);
                Box<String> strBox = new Box<>("Hello Generics");

                System.out.println("Integer Box: " + intBox.getValue());
                System.out.println("String Box: " + strBox.getValue());

                // Using the generic method with different array types
                Integer[] numbers = { 1, 2, 3, 4, 5 };
                String[] words = { "Java", "Generics", "Lab" };

                System.out.print("Numbers: ");
                General.printArray(numbers);

                System.out.print("Words: ");
                General.printArray(words);
        }
}