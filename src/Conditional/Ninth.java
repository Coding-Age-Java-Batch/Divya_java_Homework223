package Conditional;

import java.util.Scanner;

//1.Develop a calculator program that takes two numbers and an
//operator (+, -, *, /) as input and performs the operation
//using a switch statement.
 class Ninth {
     public static void main(String[]args){
         Scanner sc = new Scanner(System.in);
         System.out.println("enter your first num:");
         int a=sc.nextInt();
         System.out.println("enter your sec num:");
         int b=sc.nextInt();
         System.out.println("enter your operator");
         char op=sc.next().charAt(0);

         switch (op){
             case '+':
                 System.out.println("add :"+ (a+b));
                 break;
             case '-':
                 System.out.println("sub :"+ (a-b));
                 break;
             case '*':
                 System.out.println("mul :"+ (a*b));
                 break;
             case '/':
                 System.out.println("div :"+ (a/b));
                 break;
             default:
                 System.out.println("not valide");
                 break;
         }
     }
}
