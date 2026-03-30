package Loop;

import java.util.Scanner;

//Q10. Write a program to take a number from the user and print the factorial of
//the given number.
//Ex: input : 3 output : multi= 6
class Tenth {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your num:");
        int num=sc.nextInt();
        int i=1;
        int mul=1;
        while(i<=num){
            mul=mul*i;
            i++;
        }
        System.out.println("mul is :" + mul);
    }
}
