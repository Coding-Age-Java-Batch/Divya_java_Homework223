package Test.Method;

// Arithmetic Exception Handling
//Problem: Handle a division by zero error using exception handling.
//Requirements:
//● Accept two integers as input (numerator and denominator).
//● Use try-catch to catch ArithmeticException when denominator is
//zero.
//● Display a proper error message to the user.
//Test Scenario:
//Input: 10 and 0
//Output: “Error: Cannot divide by zero.”

import java.util.Scanner;

class ExcepEx {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your num:");
        int a=sc.nextInt();
        System.out.println("Enter your sec num:");
        int b=sc.nextInt();

        try{
            int result=a/b;
            System.out.println("result:" + result);
        } catch (Exception e) {
            System.out.println("error: cannot divided by zero");
        }
    }

}
