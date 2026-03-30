package Instance;
//Instruction:
//Create a class Person with a method showDetails() that prints "Person details".
//Create a class Student that inherits from Person and overrides showDetails() to print
//"Student details".
//Sample Output: Student details

class Person {
    void Detail(){

        System.out.println("person detail");
    }
}
class Student extends Person{

    void Detail(){

        System.out.println("student details");
    }
    public static void main(String[] args) {
        Student ac = new Student();
        ac.Detail();
    }
}
