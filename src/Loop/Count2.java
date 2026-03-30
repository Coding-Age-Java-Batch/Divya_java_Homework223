package Loop;

import java.util.Scanner;

//Q23. Write a program to take two numbers from the user and print the count of
//numbers present between them.
//Ex: input : a= 4 , b= 8 output : count = 3
 class Count2 {
     public static void main(String [] args){
         Scanner sc = new Scanner(System.in);
         System.out.println("enter your first num:");
         int a = sc.nextInt();
         System.out.println("enter your sec num:");
         int b = sc.nextInt();
         int count=0;
         while(a<b){
             count++;
             a++;
         }
         System.out.println(count);
     }
}
