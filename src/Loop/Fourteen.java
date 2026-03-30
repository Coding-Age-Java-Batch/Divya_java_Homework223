package Loop;
//Q14. Write a program to take two numbers from the user and .Find an odd
//number between them.
//Ex: input : a= 2 , b= 7 output : Odd number = 3 , 5 ,
import java.util.Scanner;

 class Fourteen {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your first num:");
        int num1=sc.nextInt();
        System.out.print("enter your sec num:");
        int num2=sc.nextInt();
        while(num1<=num2){
            if(num1%2!=0){
                System.out.print(num1 + " " );
            }
            num1++;
        }
    }
}
