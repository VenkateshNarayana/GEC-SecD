package classesandobjects;

/*
Author :
Date   : 21-01-26
This program is to demonstrate the usage of 3 looping constructs
1. for loop
2. while loop
3. do while
*/
import java.util.Scanner;

public class LoopingConstructs {
    public static void main(String[] args) {
        int number, factNum, option = 1;
        Scanner scObject = new Scanner(System.in);
        do {
            System.out.println("Program Menu Options");
            System.out.println("====================");
            System.out.println("Option1: Print Multiplication Table");
            System.out.println("Option2: Find the Factorial of a given number");
            System.out.println("Option3: Extracting digits from a given number");
            System.out.println("Option4: Exit");
            System.out.print("\nEnter your choice[1-4]:");
            option = scObject.nextInt();
            switch (option) {
                case 1:
                    System.out.print("Enter the multiplier: ");
                    number = scObject.nextInt();
                    // multiplication table
                    for (int i = 1; i <= 10; i++) {
                        System.out.println(number + " * " + i + " = " + number * i);
                    }
                    break;
                case 2:
                    System.out.print("Enter the number for which we need factorial: ");
                    number = scObject.nextInt();
                    // finding the factorial of a number
                    factNum = 1;
                    for (int i = 1; i <= number; i++) {
                        factNum *= i;
                    }
                    System.out.println("Factorial is " + factNum);
                    break;
                case 3:
                    // Extracting the digits from a number
                    System.out.print("Enter a number for extracting digits : ");
                    number = scObject.nextInt();
                    while (number > 0) {
                        int digits = number % 10;
                        System.out.println("Digit=" + digits);
                        number /= 10;
                    }
                    break;
                case 4:
                    System.out.println("Thanks for using the program..");
                    break;
                default:
                    System.out.println("Enter a valid option(1-4)");
            }
        } while (option != 4);
    }
}
