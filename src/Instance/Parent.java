package Instance;
//Instruction:
//Create a class Parent with a constructor that prints "Parent constructor called".
//Create a class Child that inherits from Parent with its own constructor that prints
//"Child constructor called".
//Create an object of Child and observe the order of constructor calls.
//Sample Output: Parent constructor called
//Child constructor called
 class Parent {
     public Parent(){
         System.out.println("parent constructor called");
     }
}
class Child extends Parent{
     public Child(){
         System.out.println("child constructor called");
     }

    public static void main(String[] args) {
        Child ch = new Child();
    }
}
