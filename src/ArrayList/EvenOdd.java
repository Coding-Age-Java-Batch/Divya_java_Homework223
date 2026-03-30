package ArrayList;
//Question 4: Count Even and Odd Numbers
//Problem: Count number of even and odd integers in the array.
//Requirements:
//● Use loop and % operator
//● Maintain counters for both
//Test Scenario:
//Input: {1, 2, 3, 4, 5} → Output: Even = 2, Odd = 3
import java.util.Scanner;

class EvenOdd {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your size:");
        int size= sc.nextInt();
        int[] arr = new int[size];
        int count1=0;
        int count2=0;

        System.out.println("Enter your elements:");
        for(int i=0 ; i<size ; i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0 ; i<size ; i++){
            if(arr[i]%2==0){
                count1++;
            }
            else{
                count2++;
            }
        }
        System.out.println("even is:"+ count1);
        System.out.println("odd is:"+ count2);
    }
}
