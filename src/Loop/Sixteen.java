package Loop;

import java.util.Scanner;

//Q16. Write a program to take two numbers from the user and Find the sum of
//all odd numbers Present between them.
//Ex: input : a= 3 , b= 6 output : Sum of Odd number = 8
 class Sixteen {
     public static void main(String [] args){
         Scanner sc = new Scanner(System.in);
         System.out.print("enter your first num:");
         int a=sc.nextInt();
         System.out.print("enter your sec num:");
         int b=sc.nextInt();
         int sum=0;
         while(a<=b){
             if(a%2!=0){
                 sum=sum+a;
             }
             a++;
         }
         System.out.print(sum + " ");
     }
}
