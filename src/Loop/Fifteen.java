package Loop;

import java.util.Scanner;

//Q15. Write a program to take two numbers from the user and .Find the sum of
//all even numbers Present between them.
//Ex: input : a= 2 , b= 7 output : Sum of Even number = 12
class Fifteen {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your first num:");
        int a = sc.nextInt();
        System.out.print("enter your sec num:");
        int b = sc.nextInt();
        int sum=0;
        while(a<=b){
            if(a%2==0){
                sum=sum+a;
            }
            a++;
        }
        System.out.print(sum + " ");
    }
}
