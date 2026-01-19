package logicalOperators;

import java.util.Scanner;

public class LogicalOperators {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the first number");
        int  fNum=scanner.nextInt();
        System.out.println("Enter the second number");
        int  sNum=scanner.nextInt();

        if (fNum > 0 && sNum > 0)
        {
            System.out.println("Both are positive");
        } else if (fNum > 0 || sNum > 0)
        {
            System.out.println("One is positive");

        }
        else {
            System.out.println("No positive");
        }
        scanner.close();
    }

}
