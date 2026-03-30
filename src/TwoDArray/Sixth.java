package TwoDArray;

import java.util.Scanner;

//Q6. Write a program to find the maximum and minimum element present
//in the matrix.
//INPUT – 4 5 9
//        3 15 6
//        2 1 10
//OUTPUT – Maximum Num. = 15 Minimum Num. = 1
 class Sixth {
     public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         System.out.println("Enter your row:");
         int r=sc.nextInt();
         System.out.println("Enter your column:");
         int c= sc.nextInt();
         int[][] arr = new int[r][c];

         for(int i=0 ; i<r ; i++){
             for(int j = 0 ; j<c ; j++){
                 arr[i][j]=sc.nextInt();
             }
         }
         for(int i=0 ; i<r ; i++) {
             for (int j = 0; j < c; j++) {
                 
             }
         }
     }
}
