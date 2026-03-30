package Loop.For;

import java.util.Scanner;

//Q10. Write a program to take a number from the user and print the factorial of
//the given number.
//Ex: input : 3 output : multi= 6
class Tenth {
    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your num:");
        int num= sc.nextInt();
        int mul=1;

        for(int i = 1 ; i<=num ; i++){
            mul = mul*i;
        }
        System.out.print(mul);
    }
}
