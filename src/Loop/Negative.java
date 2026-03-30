package Loop;

import java.util.Scanner;

//Q22. Write a program to keep taking input from the user until he gives a
//negative number
//E.x: input : 2 , 4 , 5 , 6 , 7 , - 9
class Negative {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        int  num;

        while(true){
            System.out.println("enter num:");
            num=sc.nextInt();

            if(num<0) {
                break;
            }
        }
        System.out.println("Negative number entered: " + num);
    }
}
