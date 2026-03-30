package TwoDArray;

import java.util.Scanner;

//10.Write a program to find the sum of each row and each column of a
//matrix.
//INPUT – 12 5
//         9 7
//OUTPUT – Sum of row 1 = 17
//Sum of row 2 = 16
//Sum of Column 1 = 21
//Sum of Column 2 = 12
 class Tenth {
     public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter your row:");
         int r= sc.nextInt();
         System.out.print("Enter your column:");
         int c=sc.nextInt();
         int[][] arr=new int[r][c];

         int sumR1=0;
         int sumR2=0;
         int sumC1=0;
         int sumC2=0;

         for (int i=0 ; i<r ; i++){
             for(int j=0 ; j<c ; j++){
                 arr[i][j]=sc.nextInt();
             }
         }
         for(int i=0 ; i<r;i++){
             for(int j=0 ; j<c ; j++){
                 sumR1=arr[i][j];
                 sumC1=arr[j][i];
             }
         }
         System.out.println("sum of r1:"+ sumR1);
         System.out.println("sum of c2:"+ sumC1);
         System.out.println("sum of c2:"+ "j+1" + sumC1);
     }
}
