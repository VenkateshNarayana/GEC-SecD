package classesandobjects;

import java.util.Arrays;

public class ArrayClass {

    public static void main(String[] args) {
        int[] arr1;
        int arr2[] = { 10, 20, 30, 40, 50 };
        arr1 = new int[] { 1, 2, 3, 4, 5 };
        System.out.println("Printing using for loop and index of array");
        for (int i = 0; i < arr1.length; i++) {
            System.out.print(arr1[i] + " ");
        }
        System.out.println("\nPrinting using toString method of Array");
        System.out.println(Arrays.toString(arr2));
    }
}
