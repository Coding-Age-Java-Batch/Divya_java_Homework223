package Method;
//Q3. Calculator Class
//Create a Java class named Calculator with the following:
//Methods:
//1. add(int a, int b) – returns sum
//2. subtract(int a, int b) – returns difference
//3. multiply(int a, int b) – returns product
//4. divide(int a, int b) – returns quotient or displays error if divide by
//0
//Task:
//Create a Calculator object and test all the methods.

import java.util.Scanner;

class Calculator {

    int add(int a , int b){
        return a+b;
    }
    int sub(int a , int b){
        return a-b;
    }
    int mul(int a , int b){
        return a*b;
    }
    int div(int a, int b){
        return a/b;
    }

    public static void main(String [] args){
        Calculator sc= new Calculator();
        Scanner ac = new Scanner(System.in);
        System.out.print("enter your first num:");
        int a =ac.nextInt();
        System.out.print("enter your sec num:");
        int b= ac.nextInt();

        System.out.println("add :"+ sc.add(a,b));
        System.out.println("sub :"+ sc.sub(a,b));
        System.out.println("mul :"+ sc.mul(a,b));
        System.out.println("div :"+ sc.div(a,b));

    }
}
