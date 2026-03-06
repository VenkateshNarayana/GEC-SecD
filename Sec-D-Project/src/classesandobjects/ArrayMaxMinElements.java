package classesandobjects;

public class ArrayMaxMinElements {
    public static void main(String[] args) {
        int[] array1 = new int[] { 1, 9, 5, 4, 3, 6, 2 };
        int[] array2 = { 21, 8, 7, 17, 23, 65, 3 };

        // 1.finding maximum
        int max = array1[0];

        for (byte i = 0; i < array1.length; i++) {
            if (max < array1[i]) {
                max = array1[i];
            }
        }
        System.out.println("Array Max element is " + max);
        // 2.finding minimum
        int min = array2[0];
        for (byte i = 0; i < array2.length; i++) {
            if (min > array2[i]) {
                min = array2[i];
            }
        }
        System.out.println("Array Min element is " + min);
        // 3.find the sum of all elements
        int sumArray = 0;
        for (byte i = 0; i < array1.length; i++) {
            sumArray = sumArray + array1[i];
        }
        System.out.println("The sum of all Array1 elments is " + sumArray);
        System.out.println("The average of Array1 elements is " + (sumArray / array1.length));
    }
}