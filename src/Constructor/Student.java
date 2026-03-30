package Constructor;
//Sending Object Data to Another Class
//Create a class named Student that stores:
//● Student ID
//● Student Name
//Create another class named StudentInfoPrinter.
//Do the following:
//1. Create a method in StudentInfoPrinter that prints student details.
//2. From the Student class, call this method to print student information.
class Student {

    int id;
    String name;

    class StudentInfoPrinter {
        void studentInfo(int i, String n) {

            id = i;
            name = n;
            System.out.println("id:" + id);
            System.out.println("name: " + name);
        }
    }

    public static void main(String[]args) {

        Student sc= new Student();
    }
}
