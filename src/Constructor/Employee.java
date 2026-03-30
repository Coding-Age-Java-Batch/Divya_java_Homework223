package Constructor;
//Create a class named Employee.
//Each employee has:
//● ID
//● Name
//● Department
//Do the following:
//1. Create one constructor that takes ID, name, and department.
//2. Create another constructor that takes only ID and name.
//3. If department is not given, set it to "General".
//4. Print employee details using a method.
class
Employee {

    int id;
    String name;
    String department="general";

    public Employee(int i,String n,String d){
        id=i;
        name=n;
        department=d;

//        System.out.println("id: "+ i);
//        System.out.println("name: "+ n);
//        System.out.println("department: "+ d);
    }
    public Employee(int i, String n){
        id=i;
        name = n;
//        System.out.println("id: "+ i);
//        System.out.println("name: "+ n);
    }
    void detail(){
        System.out.println("id:"+ id);
        System.out.println("name:"+ name);
        System.out.println("dapartment: "+ department);
        System.out.println("-------------------------------");
    }

    public static void main(String [] args) {

        Employee e=new Employee(23,"soni","it");
        Employee e1=new Employee(56,"komal");

        e.detail();
        e1.detail();
    }
}
