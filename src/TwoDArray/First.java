package TwoDArray;

import java.util.Scanner;

//Q1. Write a program to take no. of row and column from user and input
//elements and print the matrix.
//INPUT – row = 2 column = 3
//9 , 3 , 6 , 1 , 3 , 8
//OUTPUT - 9 3 6
//         1 3 8
 class First {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your rows:");
        int r=sc.nextInt();
        System.out.print("Enter your column:");
        int c=sc.nextInt();
        int[][] num= new int[r][c];

        System.out.println("ENTER YOUR ELEMENTS:");

        for(int i = 0 ; i<r ; i++){
            for(int j = 0 ; j<c ; j++){
                num[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter elements are:");

        for(int i = 0 ; i<r ; i++){
            for(int j = 0 ; j<c ; j++){
                System.out.print(num[i][j] + " ");
            }
            System.out.println();
        }
    }
}
