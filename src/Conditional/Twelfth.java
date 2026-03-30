package Conditional;

import java.util.Scanner;

//2.Write a program to find the largest of three numbers using
//the ternary operator.
class Twelfth {
    public static void main(String [] args ) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your num:");
        int a = sc.nextInt();
        System.out.println("enter sec num:");
        int b = sc.nextInt();
        System.out.println("enter third num:");
        int c = sc.nextInt();

        int max =(a > b) ? ((a > c) ? a : c) : ((b > c) ? b : c);
        System.out.println("max is :"+ max);
    }
}
