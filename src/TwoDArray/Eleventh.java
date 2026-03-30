package TwoDArray;

import java.util.Scanner;

//Q11. Write a program to find the first repeating element in the matrix.
//INPUT – 1 5 2
//        3 15 4
//        6 7 15
//OUTPUT – 15 is repeated count = 2

class Eleventh {
    public static void main(String[] args) {

        Scanner sc= new Scanner(System.in);
        System.out.print("enter your row:");
        int r= sc.nextInt();
        System.out.print("enter your column:");
        int c= sc.nextInt();

        int count=0;

        int[][] arr=new int[r][c];

        System.out.println("Enter your elements:");
        for(int i=0 ; i<r;i++ ){
            for (int j=0 ; j<c ; j++){
                arr[i][j]= sc.nextInt();
            }
        }
        for(int i=0 ; i<r ; i++){
            for(int j=0 ; j<c ;j++){
                if(i==j){
                    count++;
                    break;
                }
            }
            if(count==2) {
                System.out.println("repeat element is:" + count);
            }
            else {
                System.out.println("not valid");
            }
        }

    }
}
