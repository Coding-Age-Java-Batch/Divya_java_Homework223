package Test.Method;
//Question 2: Array Index Out of Bounds
//Problem: Handle array index overflow using exception handling.
//Requirements:
//● Create an integer array of size 5.
//● Try accessing an element at index 10.
//● Use try-catch to catch ArrayIndexOutOfBoundsException.
//Test Scenario:
//Array: [1, 2, 3, 4, 5]
//Access: arr[10]
//Output: “Invalid array "
public class ArrayIndex {
    static void main(String[] args) {
        try{
            int[] arr={1,2,3};
            System.out.println(arr[5]);
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e.getMessage());
        }
    }
}
