package classesandobjects;

public class MaxOfThreeNumbers {
    public static void main(String[] args) {
        long x = 1000, y = 10020, z = 34590;
        // solution 1 - using nested if
        if (x > y) {
            if (x > z) {
                System.out.println("Greatest is x" + x);
            } else {
                System.out.println("Greatest is z" + z);
            }
        } else {
            if (y > z) {
                System.out.println("Greatest is y" + y);
            } else {
                System.out.println("Greatest is z" + z);
            }
        }
        // solution 2 - using logical operator and relational together
        if (x > y && x > z) {
            System.out.println("Greatest is x" + x);
        } else if (y > x && y > z) {
            System.out.println("Greatest is y" + y);
        } else {
            System.out.println("Greatest is z" + z);
        }
        // Solution 3 - using ternary operator
        int maxOf3 = (x > y) ? ((x > z) ? x : z) : ((y > z) ? y : z);
        System.out.println("Greatest of 3 numbers is " + maxOf3);
    }
}
