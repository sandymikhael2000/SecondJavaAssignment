package ternaryOperator;

import java.util.Scanner;

public class TernaryOperator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first number");
        int  fNum=scanner.nextInt();
        System.out.println("Enter the second number");
        int  sNum=scanner.nextInt();

        //Q1:

        /*
        String result = ( fNum> sNum)
                ? "The first number is greater"
                : (fNum < sNum)
                ? "The second number is greater"
                : "Both numbers are equal";
        System.out.println(result);
         */

        //Q2:

        String result = (fNum % 2 == 0)
                ? fNum + " is an even number"
                : fNum + " is an odd number";

        System.out.println(result);
        scanner.close();
    }
}
