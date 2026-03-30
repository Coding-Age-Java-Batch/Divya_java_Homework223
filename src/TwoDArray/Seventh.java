package TwoDArray;
//Q7. Write a program to take input in a 2d array and find the index
//number of the given element.
//INPUT – row = 2 column = 3. num = 5
//1 , 2 , 3
//6 , 5 , 4
//OUTPUT – index number = [ 1 , 1 ]

import java.util.Scanner;

class Seventh {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your row:");
        int r = sc.nextInt();
        System.out.print("Enter your column:");
        int c = sc.nextInt();
        int[][] arr = new int[r][c];


        System.out.println("Enter your elements:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.print("Enter your searching element:");
        int target = sc.nextInt();

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (arr[i][j] == target) {
                    System.out.print("index num:" + i + " , " + j);
                    return;
                }
            }
        }
        System.out.println("invalid number");
    }
}
