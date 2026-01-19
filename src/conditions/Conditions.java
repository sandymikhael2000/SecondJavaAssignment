package conditions;

import java.util.Scanner;

public class Conditions {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first number");
        int  fNum=scanner.nextInt();
        System.out.println("Enter the second number");
        int  sNum=scanner.nextInt();
        // Q1:

        /*
        if (fNum>sNum)
        {
            System.out.println("The first number is greater equals "+fNum);
        }
        else {
            System.out.println("The second  number is greater equals "+sNum);
        }
         */

        // Q2:

        if (fNum == sNum) {
            System.out.println("The two numbers are equal");
        } else {
            System.out.println("The two numbers are not equal");
        }
        scanner.close();
    }
}
