package Loop.For;

import java.util.Scanner;

//Q4.Write a program to take a number from a user and print from user input to 1.
//Ex: input : 5 output : 5 4 3 2 1 .
class Forth {
    public static void main (String [] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your num :");
        int num = sc.nextInt();

        for(int i = num ; i>0 ; i--){
            System.out.println(i);
        }
    }
}
