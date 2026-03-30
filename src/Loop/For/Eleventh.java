package Loop.For;

import java.util.Scanner;

//Q11. Write a program to take a number from the user and .Find an even number
//from 1 to a given number.
//Ex: input : num = 7 output : Even number =2,4,6;
class Eleventh {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your num:");
        int num= sc.nextInt();

        for ( int i = 1 ; i<=num ; i++){
            if(i%2==0){
                System.out.print("even num:" + i);
            }
        }
    }
}
