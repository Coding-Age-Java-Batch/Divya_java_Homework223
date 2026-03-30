package Conditional;

import java.util.Scanner;

//1.Write a program that takes a number as input and checks if
//it is positive, negative, or zero using Nested if-else.
 class Fifth {
     public static void main(String []args){
         Scanner sc = new Scanner(System.in);
         System.out.println("enter your num:");
         int num = sc.nextInt();

         if(num>0){
             System.out.println("positive");
         }
         else if (num<0){
             System.out.println("negative");
         }
         else {
             System.out.println("zero");
         }
     }

}
