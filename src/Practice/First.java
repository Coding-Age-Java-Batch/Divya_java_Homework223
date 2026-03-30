package Practice;

import java.util.Scanner;

class First {
     public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter your string:");
         String str=sc.nextLine();

         System.out.println("...............");

         System.out.println("After rev:");
         for(int i=str.length()-1; i>=0; i--){
            char ch=str.charAt(i);

             System.out.println(ch);
         }

     }
}
