package TwoDArray;
//Q5. Write a program to check if the given two matrix are equal or not.
//INPUT – First matrix = 3 2 Second matrix = 1 2
//                       1 5                 3 5
//OUTPUT – Both Matrix are not equal .

import java.util.Scanner;

class Fifth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your row:");
        int r = sc.nextInt();
        System.out.print("Enter your column:");
        int c = sc.nextInt();
        int[][] arr = new int[r][c];
        int[][] arr2 = new int[r][c];

        System.out.println("Enter your first elements:");

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter your second element");

        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                arr2[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (arr[i][j] != arr2[i][j]) {
                    System.out.println("both are not same");
                    return;

                }
            }
        }
        System.out.println("both are same");

    }
}