package Method;

import java.util.Scanner;

//Method to find Factorial
class Factorial {
    void num(int n){
        int fact=1;
        for(int i =1 ; i<=n ; i++){
            fact = fact*i;
        }
        System.out.println(fact);
    }
    public static void main(String [] args){
        Factorial sc = new Factorial();
        Scanner ac = new Scanner(System.in);
        System.out.println("enter your num:");
        int num=ac.nextInt();

        sc.num(num);
    }
}
