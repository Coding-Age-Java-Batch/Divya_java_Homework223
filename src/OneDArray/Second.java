package OneDArray;

import java.util.Scanner;

class Second {
     public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);
         System.out.print("enter your row:");
         int r=sc.nextInt();
         System.out.print("enter your column:");
         int c=sc.nextInt();
         int[][] num = new int[r][c];

         System.out.println("enter array elements:");

         for(int i = 0 ; i<r ;i++){
             for(int j =0 ; j<c ; j++){
                 num[i][j]=sc.nextInt();
             }
         }

         for(int i=0 ; i<r ; i++){
             for(int j=0 ; j<c ; j++){
                 System.out.print(num[i][j]+" ");
             }
             System.out.println();
         }
     }
}
