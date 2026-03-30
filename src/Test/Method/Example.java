package Test.Method;
//Create and use a custom exception class to check voting eligibility.
//Requirements:
//● Custom exception: UnderAgeException extends RuntimeException.
//● Throw if age < 18.
//● Catch and print message.
//Test Scenario:
//Input: 16
//Output: “You are underage for voting.”

class InvalidAge extends Exception{
    public InvalidAge(String message){
        super(message);
    }
}
class test{
    static void checkAge(int age) throws InvalidAge{
    if(age<18) {
        throw new InvalidAge("you are underage for voting");
    }
    else {
        System.out.println("you are elegible");
    }
    }

    static void main(String[] args) {
//        InvalidAge ia=new InvalidAge();
        try{
            checkAge(21);
        }
        catch (Exception e){
            System.out.printf(e.getMessage());
        }
    }
}