package Constructor;

import java.util.Scanner;

// Comparing Two Objects
//Create a class named Rectangle.
//Each rectangle has:
//● Length ● Breadth
//Do the following:
//1. Create a constructor to initialize length and breadth.
//2. Create a method that takes another rectangle as input.
//3. The method should check whether both rectangles have the same area.
//4. Print the result.
//📌 Sample Output
//Rectangle 1 and Rectangle 2 have equal area: true


class Rectangle {
    int length1;
    int breath1;

    public Rectangle(int l1,int b1){
        length1=l1;
        breath1=b1;

        System.out.println("length: "+ l1);
        System.out.println("breath: "+ b1);
    }
    void rec2(int l,int b){
        length1=l;
        breath1=b;
        System.out.println("length: "+ l);
        System.out.println("breath: "+ b);
    }
    void result(){
    }
    public static void main(String [] args){



        Scanner sc= new Scanner(System.in);
        System.out.println("enter your length:");
        int length=sc.nextInt();
        System.out.println("enter your breath:");
        int breath=sc.nextInt();

        Rectangle r= new Rectangle(23,45);
        System.out.println("---------------------------");
        r.rec2(length,breath);


    }
}
