package Test.Method;

//2. BankAccount Class
//Create a Java class named BankAccount with the following:
//Attributes:
//1. accountHolderName (String)
//2. accountNumber (String)
//3. balance (double)
//Methods:
//1. setAccountDetails(String name, String accNo, double
//balance)
//2. deposit(double amount)
//3. withdraw(double amount) – Should not allow balance to go below 0
//4. displayAccountInfo()

public class Bank {
    String accountHolderName;
    String accountNumber;
    double balance;

    void setAccountDetails(String an, String n,double b){
        accountHolderName=an;
        accountNumber=n;
        balance=b;
        System.out.println("name:" + accountHolderName);
        System.out.println(" account num:"+accountNumber);
        System.out.print(" your balance:"+ balance);
    }

    public static void main(String[] args) {
        Bank b=new Bank();
        b.setAccountDetails("divya","9008",50000);
    }
}
