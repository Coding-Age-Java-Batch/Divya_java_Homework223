package Method;

import java.util.Scanner;

class Palindrome {
     void pali(int num){
         int ori=num;
         int rev =0;
         int rem=0;
         while(num!=0){
             rem=num%10;
             rev=rev*10+rem;
             num=num/10;
         }
         if(ori==rev){
             System.out.println("palindrome");
         }
         else {
             System.out.println("not a palindrome");
         }
     }
     public static void main(String [] args){

         Scanner ac = new Scanner(System.in);
         System.out.println("enter your num:");
         int num= ac.nextInt();


         Palindrome sc = new Palindrome();
         sc.pali(num);
     }
}
