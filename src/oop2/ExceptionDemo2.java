package oop2;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionDemo2 {
    public static void main(String[] args) {
        final Scanner sc = new Scanner(System.in);  // final reference
        boolean validInput = false;

        while (!validInput) {
            try {
                System.out.print("Enter first integer: ");
                int num1 = sc.nextInt();

                System.out.print("Enter second integer: ");
                int num2 = sc.nextInt();

                int result = num1 / num2;
                System.out.println("Result: " + result);
                validInput = true;  // Exit loop if successful

            } catch (ArithmeticException e) {
                System.out.println("Error: Division by zero is not allowed.");
                sc.nextLine();  // Clear the invalid input from scanner buffer
            } catch (InputMismatchException e) {
                System.out.println("Error: Invalid input! Please enter integers only.");
                sc.nextLine();  // Clear the invalid input from scanner buffer
            }
        }

        sc.close();
        System.out.println("Scanner closed.");
    }
}
