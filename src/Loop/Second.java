package Loop;

import java.util.Scanner;

//Q2. Write a program to take a number from a user and print that number 100
//times.
//Ex: input : 3 output : 3 3 3 3 3 3 3 3 3 3 3 ……..
 class Second {
     public static void main(String [] args){
         Scanner sc= new Scanner(System.in);
         System.out.println("enter your num:");
         int num=sc.nextInt();
         int i=0;
         while(i<=100){
             System.out.println(num);
             i++;
         }
     }
}
