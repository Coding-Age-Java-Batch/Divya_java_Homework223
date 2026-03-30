package Loop.For;

import java.util.Scanner;

//Q16. Write a program to take two numbers from the user and Find the sum of
//all odd numbers Present between them.
//Ex: input : a= 3 , b= 6 output : Sum of Odd number = 8
 class sixteen {
   public static void main(String [] args){
       Scanner sc = new Scanner(System.in);
       System.out.print("enter your first num:");
       int num1=sc.nextInt();
       System.out.print("enter your sec num:");
       int num2=sc.nextInt();
       int sum=0;

       for(; num1<=num2 ; num1++){
           if(num1%2!=0){
             sum=sum+num1;
           }
       }
       System.out.println("sum od odd num:" + sum);
   }
}
