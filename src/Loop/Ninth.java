package Loop;

import java.util.Scanner;

//Q9. Write a program to take a number from the user and print the sum of 1 to
//that number.
//Ex: input : 4 output : sum = 10 . // ( 1+2+3+4 )
class Ninth {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your num:");
        int num= sc.nextInt();
        int i =1;
        int sum=0;
        while (i<=num){
            sum=sum + i;
            i++;
        }
        System.out.println("sum of: " + sum);
    }
}
