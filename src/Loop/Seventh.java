package Loop;

import java.util.Scanner;

//Q7. Write a program to take the alphabet from the user and print from 'a' to
//user input.
//Ex: input : alpha = d. output : a b c d
 class Seventh {
     public static void main(String [] args){
         Scanner sc = new Scanner(System.in);
         System.out.println("enter your char:");
         char ch=sc.next().charAt(0);
         while(ch<='d'){
             System.out.println(ch);
             ch++;
         }
     }
}
