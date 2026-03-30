package Test.Method;

import java.util.Scanner;

//Handle array index overflow using exception handling.
//Requirements:
//● Create an integer array of size 5.
//● Try accessing an element at index 10.
//● Use try-catch to catch ArrayIndexOutOfBoundsException.
//Test Scenario:
//Array: [1, 2, 3, 4, 5]
//Access: arr[10]
//Output: “Invalid array index!”
class ExcepArray {
   public static void main(String[] args) {

      try{
          int arr[]={1,2,3};
          System.out.println(arr[2]);
      }
      catch (ArrayIndexOutOfBoundsException e){
          System.out.printf("invali array index");
      }
   }

}
