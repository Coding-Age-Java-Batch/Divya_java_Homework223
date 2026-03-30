package String;

// Question 2: Check Palindrome
//Problem: Write a method that checks whether a given string is a palindrome.
//Requirements:
//● Method: public static boolean isPalindrome(String str)
//● A palindrome reads the same backward as forward.
//● Ignore case.

import java.util.Scanner;

class Palindrome {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter your string:");
         String str=sc.nextLine();


         String rev="";

         for(int i=str.length()-1 ; i>=0 ; i--){
             rev= rev + str.charAt(i);
         }
         if(str.equals(rev)){
             System.out.println("palindrome");
         }
         else{
             System.out.println("not palindrome");
         }
     }

}