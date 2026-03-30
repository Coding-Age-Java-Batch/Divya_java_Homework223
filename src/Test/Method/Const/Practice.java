package Test.Method.Const;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;

// Checked vs Unchecked Exception Demo
//Problem: Demonstrate both checked and unchecked exceptions.
//Requirements:
//● Use FileReader for checked (FileNotFoundException).
//● Use division for unchecked (ArithmeticException).
//Test Scenario:
//Try reading a non-existent file and dividing by zero;
public class Practice {
    static void main(String[] args) {
        try{
            FileReader fd = new FileReader("divya.txt");
        } catch (FileNotFoundException e) {
            System.out.println("file not found");
        }

        try{
            int a=5;
            int b=0;
            int result=a/b;
        }
        catch (ArithmeticException e){
            System.out.println("not divided");
        }
    }
}
