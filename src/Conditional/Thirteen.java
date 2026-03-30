package Conditional;

import java.util.Scanner;

//.Write a program that calculates the electricity bill based
//on usage:
//● Units <= 100: ₹5 per unit
//● Units <= 300: ₹7 per unit
//● Units > 300: ₹10 per unit
//Use an else-if for the implementation.
 class Thirteen {
     public static void main(String [] args){
         Scanner sc = new Scanner(System.in);
         System.out.println("enter your unit");
         int unit=sc.nextInt();

         if(unit <= 100){
             System.out.println("5$ per unit");
         }
         else if(unit <= 300){
             System.out.println("10$ per unit");
         }
         else{
             System.out.println("not valid");
         }
     }
}
