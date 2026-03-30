package String;

//Question 3: Count Vowels in String
//Problem: Write a method to count the number of vowels in a string.
//Requirements:
//● Method: public static int countVowels(String str)
//● Vowels: a, e, i, o, u (both cases

import java.util.Scanner;

class Count {
     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
         System.out.println("Enter your string:");
         String str= sc.nextLine();
         int countV=0;
         int countC=0;


         for(int i=0; i<str.length();i++){
             char ch=str.charAt(i);

         if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
             countV++;
         }
         else{
             countC++;
         }

         }
         System.out.println("vowels:"+ countV);
         System.out.println("consonant:"+ countC);
     }
}
