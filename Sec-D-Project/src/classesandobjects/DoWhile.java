package classesandobjects;

import java.util.Scanner;

public class DoWhile {
    public static void main(String[] args) {
        Scanner scObj = new Scanner(System.in);
        int x;
        do {
            System.out.print("Enter a positive number:");
            x = scObj.nextInt();
            System.out.println("You entered " + x);
        } while (x < 0);
    }
}
