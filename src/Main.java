//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
class Student {
String name;
int age;
int roll;
float marks;

public static void main(String[] args) {
    Student s1 = new Student();   // instance

    s1.name = "divya";
    s1.age = 19;
    s1.roll = 10;
    s1.marks = 99.9f;

    System.out.println("Name: " + s1.name);
    System.out.println("Age: " + s1.age);
    System.out.println("Roll: " + s1.roll);
    System.out.println("Marks: " + s1.marks);
}
}