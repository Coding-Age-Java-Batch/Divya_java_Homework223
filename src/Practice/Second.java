package Practice;

import java.util.Scanner;

class Second {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter your string:");
         String str=sc.nextLine();

         String rev="";

         System.out.println("After rev:");
         for (int i=str.length();i>=0;i++){
           rev=rev+str.charAt(i);

           if(str.equals(rev)){
               System.out.println("palindrome");
           }
           else{
               System.out.println("not palindrome");
           }

         }
     }
}
