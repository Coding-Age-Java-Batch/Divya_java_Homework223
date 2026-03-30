package TwoDArray;
//Q8. Write a program to take input in a 2d array and check whether the
//given number is present in the matrix or not.
//INPUT – row = 2 column = 2 num = 4
//1 , 3
//6 , 4
//OUTPUT – the given number 4 is present in the array

import java.util.Scanner;

   class Eight {
       public static void main(String[] args) {
           Scanner sc = new Scanner(System.in);
           System.out.print("Enter your row:");
           int r = sc.nextInt();
           System.out.print("Enter your column:");
           int c = sc.nextInt();
           int[][] arr = new int[r][c];


           System.out.println("Enter your element:");

           for (int i = 0; i < r; i++) {
               for (int j = 0; j < c; j++) {
                   arr[i][j] = sc.nextInt();
               }
           }
           System.out.println("enter your finding element:");
           int target = sc.nextInt();
           for (int i = 0; i < r; i++) {
               for (int j = 0; j < c; j++) {
                   if(arr[i][j]==target){
                       System.out.println("The given number  is present in the array " + target);
                       return;
                   }
               }
           }
           System.out.println("The given number is not present in the array");
       }
   }


