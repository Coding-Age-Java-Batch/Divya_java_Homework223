package Loop.For;

import java.util.Scanner;

//Q9. Write a program to take a number from the user and print the sum of 1 to
//that number.
//Ex: input : 4 output : sum = 10 . // ( 1+2+3+4 )
 class Nine {
     public static void main(String[]args){
         Scanner sc = new Scanner(System.in);
         System.out.print("enter your num:");
         int num= sc.nextInt();
         int sum=0;
         for(int i =0 ; i <= num ; i++){
             sum= sum+i;
         }
         System.out.print(sum);
     }
}
