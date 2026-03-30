package Conditional;

import java.util.Scanner;

//1.Create a program to check if a given number is even or odd
//using the ternary operator.
 class Eleventh {
     public static void main(String [] args){
         Scanner sc = new Scanner(System.in);
         System.out.print("enter your num:");
         int num=sc.nextInt();

         String result=(num%2==0) ? "even" : "odd" ;

         System.out.println("num is :" + result);
     }

}
