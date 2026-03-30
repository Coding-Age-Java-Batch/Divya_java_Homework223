package Pattern;

import java.util.Scanner;

//* # * # *
//# * # * #
//* # * # *
 class Forth {
     public static void main(String [] args){
         Scanner sc = new Scanner (System.in);
         System.out.print("enter your num:");
         int num=sc.nextInt();
         int count=1;
         for(int i =0 ; i<num ; i++){
             for(int j =0 ;j<num; j++){
                 if (count%2==0){
                     System.out.print("#");
                 }
                else {
                     System.out.print("*");

                 }
                 count++;
             }
             System.out.println();
         }
     }
}
