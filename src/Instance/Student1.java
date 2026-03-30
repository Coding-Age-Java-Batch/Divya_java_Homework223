package Instance;
// Generate Student Mark Sheet
//Instruction:
//Create a class Student with a name field and a display() method.
//Create a class MarkSheet that inherits Student, has three subject marks, and overrides
//display() to show total marks.
//Sample Output: Name: Ravi
//Total Marks: 270

 class Student1 {
  String name;

  void display(String n){
   name=n;
   System.out.println("name:" + n);
  }
}
class Marksheet extends Student1{
  void display() {
   int math = 48;
   int science = 90;
   int geo = 87;
   System.out.println("total:"+(math+science+geo));
  }

 public static void main(String[] args) {
  Marksheet mr=new Marksheet();
  mr.display("soni");
  mr.display();
 }
}
