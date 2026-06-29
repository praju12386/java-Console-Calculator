import java.sql.SQLOutput;
import java.util.Scanner;
public class Calculator {
    public static double add(double a, double b) {
        return a + b;
    }
    public static double sub(double a, double b) {
        return a - b;
    }
    public static double mul(double a, double b) {
        return a * b;
    }
    public static double div(double a, double b) {
        if (b == 0) {
            System.out.println("ERROR! Division by zero is not allowed.");
            return 0;
        }
        return a / b;
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        while (true) {
            System.out.println("\n==== JAVA CONSOLE ====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division ");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = input.nextInt();

            if (choice == 5) {
                System.out.println("Thank you for using the calculator.");
                break;
            }
            System.out.println("Enter a number: ");
            double number = input.nextDouble();
            System.out.println("Enter second number: ");
            double number2 = input.nextDouble();
            switch (choice) {
                case 1:
                    System.out.println("Result: " + add(number, number2));
                    break;
                    case 2:
                        System.out.println("Result: " + sub(number, number2));
                        break;
                        case 3:
                        System.out.println("Result: " + mul(number, number2));
                        break;
                        case 4:
                        System.out.println("Result: " + div(number, number2));
                        break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
        }

    }

}