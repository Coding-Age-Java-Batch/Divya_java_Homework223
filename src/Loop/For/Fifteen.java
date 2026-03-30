package Loop.For;

import java.util.Scanner;
//Q15. Write a program to take two numbers from the user and .Find the sum of
//all even numbers Present between them.
//Ex: input : a= 2 , b= 7 output : Sum of Even number = 12
class Fifteen {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your first num:");
        int num= sc.nextInt();
        System.out.print("enter your seec  num:");
        int  num2=sc.nextInt();
        int sum=0;
        for( ; num<=num2 ; num++){
            if(num%2==0){
            sum=sum+num;
            }
        }
        System.out.println("sum od even num:" + sum);
    }
}
