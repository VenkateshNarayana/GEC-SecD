package classesandobjects;

/*
Author :
Date   : 19-01-26
Use of conditional construct to find max of 2 numbers
1. if
2. if /else
3. if /else if/else
4. nested if
5. switch case
6. ternary operator(?:)

Data types : 
byte,short,int,long - %d
float,double - %f
char - %c
boolean - %b(true/false) or %B(TRUE/FALSE)
*/
public class MaxOf2Number {
    public static void main(String[] args) {
        byte $1stNumber = 25, $2ndNumber = 45;

        // solution 1 - using if
        if ($1stNumber > $2ndNumber) {
            System.out.println("Greatest is 1st Number :" + $1stNumber);
        } else {
            System.out.println("Greatest is 2nd Number :" + $2ndNumber);
        }
        // solution 2 - using ternary operator
        byte maxOf2 = ($1stNumber > $2ndNumber) ? $1stNumber : $2ndNumber;
        System.out.println("Max of " + $1stNumber + " and " + $2ndNumber + " is " + maxOf2);
        System.out.printf("Max of %d and %d is %d", $1stNumber, $2ndNumber, maxOf2);
    }
}
