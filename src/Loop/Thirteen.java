package Loop;

import java.util.Scanner;

//Q13. Write a program to take two numbers from the user and .Find an even
//number between them.
//Ex: input : num1 = 2 , num2=7 output : Even number = 2 , 4 , 6 .
class Thirteen {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your first num:");
        int num1=sc.nextInt();
        System.out.print("enter your sec num:");
        int num2=sc.nextInt();
        while(num1<=num2){
            if(num1%2==0){
                System.out.print(num1 + " " );
            }
            num1++;
        }
    }
}
