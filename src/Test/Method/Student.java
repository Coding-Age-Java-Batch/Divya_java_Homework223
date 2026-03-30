package Test.Method;

//Q1. Student Class
//Create a Java class named Student with the following:
//Attributes:
//1. name (String)
//2. rollNumber (int)
//3. marks (double)
//Methods:
//1. setDetails(String name, int rollNumber, double marks)
//2. displayInfo() – Prints all details
//3. hasPassed() – Returns true if marks >= 40, else false

import java.util.Scanner;

class Student {
     String name;
     int rollNo;
     double marks;

     void setDeatils(String n, int r, double m){
         name=n;
         rollNo=r;
         marks=m;
     }
     void displayInfo(){
         System.out.println("student name:" + name);
         System.out.println("student roll no:" + rollNo);
         System.out.println("student marks:" + marks);
     }
     void hasPassed(){
         if (marks>=40){
             System.out.println("true");
         }
         else{
             System.out.println("false");
         }
     }

     public static void main() {
         Scanner sc = new Scanner(System.in);
         Student ad =new Student();

         ad.setDeatils(sc.nextLine(), sc.nextInt(), sc.nextInt());
         ad.displayInfo();
         ad.hasPassed();



     }
}
