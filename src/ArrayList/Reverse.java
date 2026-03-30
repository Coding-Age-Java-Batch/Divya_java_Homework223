package ArrayList;

import java.util.Scanner;

//Question 2: Reverse Array
//Problem: Reverse the elements of an array in-place.
//Requirements:
//● Swap elements from start to end using loop
//● Do not use extra array
//Test Scenario:
//Input: {1, 2, 3, 4} → Output: {4, 3, 2, 1}

public class Reverse {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your size:");
        int size= sc.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter your elements:");
        for(int i = 0 ; i<size ; i++){
            arr[i]=sc.nextInt();
        }
        System.out.println("Before rev:");
        for(int i=0 ; i<size ; i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
        System.out.println("after rev:");
        for(int j=size-1;j>=0;j--){
            System.out.print(arr[j]+" ");
        }

    }
}
