package ArrayList;
//Question 1: Sum of Array Elements
//Problem: Calculate the sum of all elements in an integer array.
//Requirements:
//● Accept or define an integer array
//● Use loop to calculate the total
//● Return or print the sum
//Test Scenario:
//Input: {1, 2, 3, 4} → Output: 10

import java.util.Scanner;

class First{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your size:");
        int size= sc.nextInt();
        int[] arr = new int[size];
        int sum=0;
        System.out.println("enter your elements");
        for(int i=0 ; i<size ; i++){
            arr[i]=sc.nextInt();
            sum=sum+arr[i];
        }
        
        System.out.println("sum of elements:"+ sum);
    }
}