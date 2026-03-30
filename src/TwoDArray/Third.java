package TwoDArray;

import java.util.Scanner;

//Write a program to take input in a 2d array and find the sum of
//elements.
//INPUT – row = 2 column = 3
//2 , 5 , 8
//9 , 1 , 4
//OUTPUT – sum = 29

 class Third {

 public static void main(String[] args) {

  Scanner sc = new Scanner(System.in);
  System.out.print("Enter your row:");
  int r = sc.nextInt();
  System.out.print("Enter your column:");
  int c = sc.nextInt();
  int[][] arr = new int[r][c];
  int sum = 0;

  System.out.println("Enter your elements:");

  for (int i = 0; i < r; i++) {
   for (int j = 0; j < c; j++) {
    arr[i][j] = sc.nextInt();
    sum = sum + arr[i][j];
   }
  }
  System.out.println("sum of elements are:");

  for (int i = 0; i < r; i++) {
   for (int j = 0; j < c; j++) {
   }
  }
  System.out.print(sum);
 }
}
