package Loop;
//Q12. Write a program to take a number from the user and .Find an odd number
//from 1 to a given number.
//Ex: input : num=7 output : Odd number = 3 , 5 , 7.
import java.util.Scanner;

class Twelfth {
    public static void main(String [] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter your num:");
        int num=sc.nextInt();
        int i =1;
        while(i<=num){
            if (i%2!=0){
                System.out.print(i + " ");
            }
            i++;
        }
    }
}
