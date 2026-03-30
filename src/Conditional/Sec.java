package Conditional;

import java.util.Scanner;

//2.Write a program to determine whether a year is a leap year
//using nested if-else.
class Sec {
    public static void main(String[] args){
        Scanner sc = new Scanner (System.in);

        System.out.print("enter your year:");

        int year=sc.nextInt();

        if(year%4==0&&year%100!=0||year%400==0){
            System.out.println("leap year");
        }
        else{
            System.out.println("not leap:");
        }
    }
}
