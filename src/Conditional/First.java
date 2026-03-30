package Conditional;
//1.Write a program to find the largest of two numbers using
//if-else.

import java.util.Scanner;

class First {
    public static void main(String[]args){
        Scanner sc =new Scanner(System.in);
        System.out.println("enter your first num:");
        int a= sc.nextInt();
        System.out.println("enter your sec num:");
        int b=sc.nextInt();

        if (a>b){
            System.out.println("a is max:");
        }
        else{
            System.out.println("b is max:");
        }

    }
}
