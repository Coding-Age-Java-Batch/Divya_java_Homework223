package Loop.For;

import java.util.Scanner;

//Q14. Write a program to take two numbers from the user and .Find an odd
//number between them.
//Ex: input : a= 2 , b= 7 output : Odd number = 3 , 5 ,
class Fortheen {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter your first num:");
        int num=sc.nextInt();
        System.out.print("enter your sec num:");
        int num2= sc.nextInt();

        for(; num<=num2;num++){
            if(num%2!=2){
                System.out.print(num);
            }
        }
    }
}
