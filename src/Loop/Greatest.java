package Loop;

import java.util.Scanner;

//Q24. Write a program to take two numbers from the user and find the greatest
//common factor of them.
//E.x : input : num1= 10, num2= 15
//output : 5 is the Greatest Common Factor of 10 and 15
 class Greatest {
     public static void main(String[]args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("enter your first num:");
         int a = sc.nextInt();
         System.out.println("enter your sec num:");
         int b = sc.nextInt();
         while (b != 0) {
             int rem = a % b;
             a = b;
             b = rem;
         }

         System.out.println("GCD = " + a);

     }
}
