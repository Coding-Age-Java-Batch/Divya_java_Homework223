package Loop.For;

import java.util.Scanner;

//Q18. Write a program to take two numbers from the user, one as a base and
//second as a power calculate and print.
//        Ex: input : base =2 power =3 output : 8
 class seventeen {
     public static void main(String [] args){
         Scanner sc = new Scanner(System.in);
         System.out.print("enter your base:");
         int base=sc.nextInt();
         System.out.print("enter your power:");
         int power=sc.nextInt();
         int result=1;
         for(int i=1;i<=power;i++) {
             result = result * base;

         }
         System.out.print(result);
     }
}
