package com.pluralsight;
import java.util.Scanner;

public class BasicCalculator {
    
    public static void main(String[] args) {
//        Enter the first number: 5
//        Enter the second number: 12
//        Possible calculations:
//                (A)dd
//                (S)ubtract
//                (M)ultiply
//                (D)ivide
//        Please select an option: M
//        5 * 12 = 60

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the First Number: ");
        double firstNumber = scanner.nextDouble();
        System.out.print("Enter the Second Number: ");
        double secondNumber = scanner.nextDouble();
        System.out.println("First Number: " + firstNumber);
        System.out.println("Second Number: " + secondNumber);
        System.out.println("Multiply Result: " + (secondNumber*firstNumber));


    }
}
