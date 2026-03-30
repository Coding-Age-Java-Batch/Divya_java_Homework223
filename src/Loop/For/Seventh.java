package Loop.For;

import java.util.Scanner;

//Q7. Write a program to take the alphabet from the user and print from 'a' to
//user input.
//Ex: input : alpha = d. output : a b c d
class Seventh {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("entr your char:");
        char ch=sc.next().charAt(0);
        for(;ch<='d';ch++){
            System.out.print(ch + " ");
        }
    }
}
