package Test.Method;
//Problem: Use throw to manually throw an exception.
//Requirements:
//● Method: checkPositive(int number)
//● If number < 0, throw IllegalArgumentException.
//● Catch and display error.
//Test Scenario:
//Input: -5
//Output: “Number must be positive.”
public class Throw {
  void checkAge(int a){
      if(a<0){
          throw new IllegalArgumentException("number must be positive:");
      }
      System.out.println("valid");
  }

    static void main(String[] args) {
        Throw t= new Throw();
        try{
            t.checkAge(56);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}