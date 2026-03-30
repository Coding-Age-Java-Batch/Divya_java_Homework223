package String;

// Question 1: Reverse a String
//Problem: Write a method to reverse a given string.
//Requirements:
//● Method: public static String reverse(String str)
//● Do not use StringBuilder or StringBuffer.
//● Return the reversed string.

class First {

    public static String reverse(String str){
        String str1 = "";
        for (int i = str.length()-1; i >= 0; i--) {
            str1 =str1 + str.charAt(i);
        }
        return str1;
    }

    public static void main(String[] args) {
        String str = "mam";
        System.out.println(First.reverse(str));
    }
}