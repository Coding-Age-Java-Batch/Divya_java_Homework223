package Method;

//method to find maximum of three numbers

import java.util.Scanner;

class Maximum {
     void max(int a, int b, int c){
         if(a>b && a>c){
             System.out.println("a is max");
         }
         else if(b>a && b>c){
             System.out.println("b is max");
         }
         else{
             System.out.println("c is max");
         }
     }
     public static void main(String [] args){
         Maximum sc = new Maximum();
         Scanner ac= new Scanner(System.in);
         System.out.print("enter your first num:");
         int a=ac.nextInt();
         System.out.print("enter your sec num:");
         int b = ac.nextInt();
         System.out.print("enter your third num:");
         int c = ac.nextInt();

         sc.max(a,b,c);
     }
}
