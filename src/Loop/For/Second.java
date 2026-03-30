package Loop.For;

import java.util.Scanner;

//Q2. Write a program to take a number from a user and print that number 100
//times.
//Ex: input : 3 output : 3 3 3 3 3 3 3 3 3 3 3 ……..
class Second {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your num:");
        int num= sc.nextInt();

        for(int i = 0 ; i<=100 ; i++){
            System.out.print(num);
        }
    }
}
