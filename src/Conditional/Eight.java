package Conditional;

import java.util.Scanner;

class Eight {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("enter your marks:");
        int marks=sc.nextInt();

        if(marks>=90 && marks<100){
            System.out.print("grade A");
        }
        else if(marks>=80 && marks<90){
            System.out.print("grade b");
        }
        else if(marks>=70 && marks<80){
            System.out.print("grade c");
        }
        else if(marks>=60 && marks<70){
            System.out.print("grade d");
        }
        else if(marks>=50 && marks<60){
            System.out.print("grade e");
        }
        else{
            System.out.println("fail");
        }
    }
}
