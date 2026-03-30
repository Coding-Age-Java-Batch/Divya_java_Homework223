package Loop;

import java.util.Scanner;

//Q19. Write a program to take a number from the user and count the digit
//present in that number .
//Ex: input : num = 1835 output : Digit count = 4
class Count {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your num:");
        int num=sc.nextInt();
        int count=0;
        while(num!=0){
            num=num/10;
            count++;
        }
        System.out.println(count);
    }
}
