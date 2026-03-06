package classesandobjects;

public class ArrayReverse {
    public static void main(String[] args) {
        int arr[] = { 4, 3, 1, 5, 2, 6, 8 };
        System.out.println(java.util.Arrays.toString(arr));
        int arrNew[] = new int[arr.length];
        for (int i = arr.length - 1, j = 0; i >= 0; i--, j++) {
            arrNew[j] = arr[i];
        }
        System.out.println(java.util.Arrays.toString(arrNew));
        for (int i = 0; i < arr.length; i++) {
            arr[i] = arrNew[i];
        }
        System.out.println(java.util.Arrays.toString(arr));

        // solution2
        int start, end;
        for (start = 0, end = arr.length - 1; start < end; start++, end--) {
            // swap
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
        }
        System.out.println("REverse:" + java.util.Arrays.toString(arr));
    }
}
