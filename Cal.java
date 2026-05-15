import java.util.*;
class Calculator{

    double num1, num2, result;
    void add(double a, double b) {
        result = a + b;
        System.out.println("Addition = " + result);
    }
    void subtract(double a, double b) {
        result = a - b;
        System.out.println("Subtraction = " + result);
    }
    void multiply(double a, double b) {
        result = a * b;
        System.out.println("Multiplication = " + result);
    }
    void divide(double a, double b) {

        if (b != 0) {
            result = a / b;
            System.out.println("Division = " + result);
        } else {
            System.out.println("Cannot divide by zero!");
        }
    }
}

public class Cal{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Calculator obj = new Calculator();

        System.out.println("===== JAVA CALCULATOR =====");
        System.out.print("Enter First Number: ");
        double num1 = sc.nextDouble();

        System.out.print("Enter Second Number: ");
        double num2 = sc.nextDouble();
        System.out.println("\nChoose Operation:");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.println("4. Division");

        System.out.print("Enter Your Choice: ");
        int choice = sc.nextInt();
        switch(choice) {

            case 1:
                obj.add(num1, num2);
                break;

            case 2:
                obj.subtract(num1, num2);
                break;

            case 3:
                obj.multiply(num1, num2);
                break;

            case 4:
                obj.divide(num1, num2);
                break;

            default:
                System.out.println("Invalid Choice!");
        }
    }
}