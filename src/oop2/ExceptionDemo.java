package oop2;
import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionDemo {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);

        try{
            System.out.print("Enter first integer: ");
            int num1 = sc.nextInt();

            System.out.print("Enter second Integer: ");
            int num2 = sc.nextInt();

            int result = num1/num2;
            System.out.println("Result: " + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Division by zero is not allowed.");
        } catch (InputMismatchException e) {
            System.out.println("Error: Invalid input! Please enter integers only.");

        }finally {
            sc.close();
            System.out.println("Scanner closed.");
        }
    }

}
