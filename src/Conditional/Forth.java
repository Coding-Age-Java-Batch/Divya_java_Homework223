package Conditional;

import java.util.Scanner;

//4.Write a C program to check whether a triangle is valid or
//not if angles are given.
 class Forth {
     public static void main(String [] args){
         Scanner sc = new Scanner(System.in);
         System.out.print("enter your first angle:");
         int a = sc.nextInt();
         System.out.print("enter your sec angle:");
         int b = sc.nextInt();
         System.out.print("enter your third angle:");
         int c = sc.nextInt();
         if(a>0 && b>0 && c>0 || a+b+c==180){
             System.out.println("triangle");
         }
         else{
             System.out.println("not triangle");
         }
     }
}
