package TwoDArray;
//Q4. Write a program to take input in a 2d array and find the product of
//elements.
//INPUT – row = 2 column = 3
//1 , 2 , 3
//6 , 5 , 4
//OUTPUT – product = 720

import java.util.Scanner;

public class Forth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your rows:");
        int r = sc.nextInt();
        System.out.print("Enter your column:");
        int c = sc.nextInt();

        int[][] arr = new int[r][c];

        int product = 1;

        System.out.println("Enter your elements:");

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
                product = product * arr[i][j];
            }
        }
        System.out.println("Enter elements are:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {

            }
            System.out.println();
        }
        System.out.print(product);
    }
}
