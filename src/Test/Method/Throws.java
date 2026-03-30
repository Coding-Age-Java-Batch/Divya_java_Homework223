package Test.Method;
//Throws Keyword
//Problem: Use throws to declare exception in method signature.
//Requirements:
//● Method: readFile()
//● Declare throws FileNotFoundException.
//● Handle in main().
//Test Scenario:
//Input: Non-existent file
//Output: Proper exception message in main()


import java.io.FileNotFoundException;
import java.io.FileReader;

public class Throws {

    // method with throws
    void readFile() throws FileNotFoundException {
        FileReader fr = new FileReader("divya.txt");
    }

    public static void main(String[] args) {

        Throws t = new Throws();

        try {
            t.readFile(); // method call
        }
        catch (FileNotFoundException e) {
            System.out.println("File not found: " + e.getMessage());
        }
    }
}

