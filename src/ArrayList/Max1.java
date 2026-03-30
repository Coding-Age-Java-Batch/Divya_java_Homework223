package ArrayList;
//Question 3: Find Maximum Element
//Problem: Find the maximum value in an array.
//Requirements:
//● Traverse the array using a loop
//● Compare and store max value
//Test Scenario:
//Input: {10, 5, 40, 25} → Output: 40

import java.util.Scanner;

class Max1 {
     public static void main(String[] args){
         Scanner sc = new Scanner(System.in);
         System.out.print("Enter your size:");
         int size=sc.nextInt();
         int[] arr = new int[size];


         System.out.println("Enter your elements:");
         for(int i=0 ; i<size ; i++){
             arr[i]=sc.nextInt();
         }

         int max=arr[0];
         int min=arr[0];

         for(int i=1 ;i<size ; i++){
             if(arr[i]>max){
                 max=arr[i];
             }
             if(arr[i]<min){
                 min=arr[i];
             }
         }
         System.out.println("max is:" + max);
         System.out.println("min is:" + min);
     }
}
