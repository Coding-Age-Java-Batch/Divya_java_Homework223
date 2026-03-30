package Method;

import java.util.Scanner;

//Method to reverse a number
class Reverse {

    void rev(int num){
        int rev=0;
        int rem=0;

        while(num!=0){
            rem=num%10;
            rev=rev*10+rem;
            num=num/10;
        }
        System.out.println(rev);
    }
    public static void main(String [] args){
        Reverse sc = new Reverse();
        Scanner ac = new Scanner(System.in);
        System.out.println("enter your num:");
        int num=ac.nextInt();

        sc.rev(num);
    }
}
