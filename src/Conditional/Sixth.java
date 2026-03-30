package Conditional;

import java.util.Scanner;
//2.Write a program to determine whether a year is a leap year
//using Nested if-else.
class Sixth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your year:");
        int year = sc.nextInt();
        if (year % 4 == 0) {
            if (year % 100 == 0) {
                if (year % 400 == 0) {
                    System.out.println("Leap year");
                }else{
                        System.out.println("Not a leap year");
                    }
                } else {
                    System.out.println("Leap year");
                }
            } else {
                System.out.println("Not a leap year");
            }
        }
    }

