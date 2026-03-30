package Conditional;
//2.Develop a program that determines whether a given
//character is uppercase, lowercase, a digit, or a special
//character using a switch statement.
 class Tenth {
     public static void main(String [] args){
         char ch='a';
                 switch (ch) {

                     default:
                         if (ch >= 'A' && ch <= 'Z') {
                             System.out.println("Upper case letter");
                         }
                         else if (ch >= 'a' && ch <= 'z') {
                             System.out.println("Lower case letter");
                         }
                         else if (ch >= '0' && ch <= '9') {
                             System.out.println("Digit");
                         }
                         else {
                             System.out.println("Special character");
                         }
                         break;
                 }
             }
         }
