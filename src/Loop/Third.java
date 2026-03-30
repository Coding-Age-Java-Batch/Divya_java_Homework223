package Loop;

import java.util.Scanner;

//Q3. Write a program to take a number from the user and print from 1 to till the
//user's input.
//Ex: input : 5 output : 1 2 3 4 5
 class Third {
     public static void main(String [] args){
         Scanner sc = new Scanner(System.in);
         System.out.println("enter your num:");
         int num=sc.nextInt();
         int i=1;
         while(i<=num){
             System.out.println(i);
             i++;
         }
     }
}
