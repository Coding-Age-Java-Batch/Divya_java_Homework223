package Method;
// Q1. Student Class
//Create a Java class named Student with the following:
//Attributes:
//1. name (String)
//2. rollNumber (int)
//3. marks (double)
//Methods:
//1. setDetails(String name, int rollNumber, double marks)
//2. displayInfo() – Prints all details 3. hasPassed() – Returns true if marks >= 40, else false
//Task:
//Create a Student object, set details, and test displayInfo() and
//hasPassed() methods.


class Student {
    String name;
    int roll_num;
    double marks;

    void setDetails(String n , int r , double m){
        name = n;
        roll_num= r;
        marks=m;

    }

    void displayInfo(){
        System.out.println("name :" + name);
        System.out.println("roll num:"+ roll_num);
        System.out.println("marks: "+ marks);
    }

    void hasPassed(){
        if(marks>=40){
            System.out.println("passed");
        }
        else{
            System.out.println("fail");
        }
    }

    public static void main(String [] args){
        Student sc = new Student();

        sc.setDetails("divya", 1 , 99);
        sc.displayInfo();
        sc.hasPassed();
    }
}
