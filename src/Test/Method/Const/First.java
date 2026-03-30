package Test.Method.Const;

// Question 1: Creating Multiple Constructors
//Create a class named Book that stores information about a book.
//The book should have:
//● Title
//● Author
//● Price
//Do the following:
//1. Create one constructor that takes title, author, and price.
//2. Create another constructor that takes only title and author.
//3. If price is not provided, set the price as 250 by default.
//4. Create a method that prints book details.
//📌 Sample Output
//Title: Java Essentials
//Author: John Doe
//Price: 250

 class First {
    String title;
    String author;
    int price=250;

    public First(String t, String a, int p){
       title=t;
       author=a;
       price=p;
       System.out.println("title:" + t);
       System.out.println("author:" + a);
       System.out.println("price:" + p);
    }
    public First(String t,String a){
       title=t;
       author=a;

       System.out.println("title:"+  t);
       System.out.println("author:" + a);

    }

    public static void main(String[] args) {
       First f = new First("java","divya",90);
       System.out.println(".......................");
       First F1=new First("jdk","soni");

    }
}
