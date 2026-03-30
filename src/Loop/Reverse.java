package Loop;

import java.util.Scanner;

//Q20. Write a program to take a number from the user and reverse that
//number .
//E.x: input : num = 435 output : Reverse num = 534
 class Reverse {
     public static void main(String [] args){
         Scanner sc = new Scanner(System.in);
         System.out.println("enter your num:");
         int num= sc.nextInt();
         int rev=0;
         int rem=0;
         while(num!=0){
             rem=num%10;
             rev=rev*10+rem;
             num=num/10;
         }
         System.out.print(rev);
     }
}
