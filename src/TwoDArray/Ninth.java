package TwoDArray;
//. Write a program to add two matrix together.
//INPUT – First matrix = 3 6 second matrix = 6 9
//                       4 8                 5 2
//OUTPUT – sum of matrix = 9 15
//                         9 10

import java.util.Scanner;

class Ninth {
     public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);
         System.out.print("Enter your row:");
         int r= sc.nextInt();
         System.out.print("Enter your column:");
         int c= sc.nextInt();
         int[][] arr1= new int[r][c];
         int[][] arr2 = new int[r][c];

         int sum=0;

         System.out.println("Enter your first matrix:");

         for(int i = 0 ; i<r ; i++){
             for(int j=0 ; j<c ; j++){
                 arr1[i][j]=sc.nextInt();
             }
         }
         System.out.println("Enter your second matrix:");

         for(int i=0 ; i<r ; i++){
             for(int j =0 ; j<c ; j++){
                 arr2[i][j]=sc.nextInt();
             }
         }
         System.out.println("Sum of both matrix is:");

         for(int i=0 ; i<r ; i++) {
             for (int j = 0; j < c; j++) {
                 sum = arr1[i][j] + arr2[i][j];
                 System.out.print(sum + " ");
             }
             System.out.println();
         }
     }
}
