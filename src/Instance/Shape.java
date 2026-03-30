package Instance;
//Question 4: Calculate the Area of a Rectangle
//Instruction:
//Create a class Shape with a method area() that prints "Calculating area...".
//Create a class Rectangle that inherits from Shape and has length and breadth fields.
//Override the area() method to calculate and display the rectangle area.
//Sample Output: Area of Rectangle: 50


 class Shape {
     void area(){
         System.out.println("calculation area......");
     }
}
class Rectangle extends Shape{
     int length=5;
     int breadth=10;

     void area(){
         System.out.println("area:"+(length*breadth));
     }

    public static void main(String[] args) {

         Rectangle r= new Rectangle();
         r.area();
    }

}
