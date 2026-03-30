package Method;

import java.util.Scanner;

//Method to check Even or Odd
class Even {
    void even(int num){
        if(num%2==0){
            System.out.println("even");
        }
        else{
            System.out.println("odd");
        }
    }
    public static void main(String [] args){
        Even sc = new Even();
        Scanner ac = new Scanner(System.in);
        System.out.print("enter your num:");
        int num=ac.nextInt();

        sc.even(num);
    }
}
