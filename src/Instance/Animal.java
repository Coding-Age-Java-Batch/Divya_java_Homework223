package Instance;
//Question 1: Display Animal Sound
//Instruction:
//Create a base class Animal with a method makeSound().
//Create a derived class Dog that overrides makeSound() to print "Dog barks".
//Sample Output: Dog barks
class Animal {

    void makeSound(){

        System.out.println("make dog sound");
    }
}
class Dog extends Animal{

    void makeSound(){

        System.out.println("dog barks");

    }
    public static void main(String[]args) {
        Dog sc = new Dog();
        sc.makeSound();
    }
}
