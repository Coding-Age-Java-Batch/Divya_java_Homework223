package Conditional;

import java.util.Scanner;

//3.Write a C program to input cost price and selling price of
//a product and check profit or loss using if-else.
class Third {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your selling price:");
        int sp=sc.nextInt();
        System.out.println("enter youe cost price:");
         int cp=sc.nextInt();
         if(sp>cp){
             System.out.println("profit");
         }
         else if(cp>sp){
             System.out.println("loss");
         }
         else{
             System.out.println("no profit no loss:");
         }
    }

}
