package arithmeticOperations;

import java.util.Scanner;

public class ArithmeticOperations {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first number");
       int  fNum=scanner.nextInt();
        System.out.println("Enter the second number");
        int  sNum=scanner.nextInt();

        // Q1 Sum of two numbers:

        /*
        int sum =fNum+sNum;
        System.out.println("The sum of two numbers are "+ sum);
         */

        //  Q2 difference of two numbers:

        /*
        int difference =fNum-sNum;
        System.out.println("The differences of two numbers are "+ difference);
         */

        //  Q3 product of two numbers:

        /*
        int product =fNum*sNum;
        System.out.println("The differences of two numbers are "+ product);
       */

        //  Q4 reminder of two numbers:

        int remainder =fNum%sNum;
        System.out.println("The differences of two numbers are "+ remainder);

      scanner.close();
    }
}
