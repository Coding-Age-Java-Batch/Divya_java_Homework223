package Loop.For;

import java.util.Scanner;

// 1 2 3 4 5 print
 class Third {
     public static void main (String [] args){
         Scanner sc = new Scanner(System.in);
         System.out.print("enter your num:");
         int num = sc.nextInt();

         for (int sp = 1 ; sp<=num ; sp++){
             System.out.println(sp);
         }
     }
}
