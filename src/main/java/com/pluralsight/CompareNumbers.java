package com.pluralsight;

import java.util.Scanner;

public class CompareNumbers {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Input a number: ");
        int inputNumber = scanner.nextInt();



        boolean evenResult = isEven(inputNumber);
        System.out.println("This number is even: " + evenResult);

        boolean positiveResult = isPositive(inputNumber);
        System.out.println("This number is positive: " + positiveResult);
    }
    public static boolean isEven(int inputNumber){
        return inputNumber % 2 == 0;

    }

    public static boolean isPositive(double inputNumber){
        return inputNumber > 0;

    }
}
