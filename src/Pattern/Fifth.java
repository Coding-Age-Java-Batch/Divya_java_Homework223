package Pattern;

import java.util.Scanner;

//1
//2 3
//4 5 6
class Fifth {
   public static void main(String [] args) {
       Scanner sc = new Scanner (System.in);
       System.out.print("enter your num:");
       int num=sc.nextInt();
       int count=1;
        for(int i =0 ; i<=num ; i++){
            for(int j=0 ; j<i ; j++){
                System.out.print(count++);
            }
            System.out.println();
        }
    }
}
