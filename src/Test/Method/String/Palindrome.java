package Test.Method.String;
//2: Check Palindrome
//Problem: Write a method that checks whether a given string is a palindrome.
//Requirements:
//● Method: public static boolean isPalindrome(String str)
//● A palindrome reads the same backward as forward.
//● Ignore case.
//Test Scenario:
//Input: "Madam"
public class Palindrome {
    public static boolean isPalindrome(String str) {
        String rev = "";
        for (int i = str.length() - 1; i >= 0; i++) {
            rev = rev + str.charAt(i);
        }
        if (str.equals(rev)) {
            return true;
        } else {
            return false;
        }
    }

    public static void main(String[] args) {

        Palindrome p1 = new Palindrome();
        String s = "madam";
        if (p1.isPalindrome(s)) {
            System.out.println("palindrome");
        } else {
            System.out.println("not palin");
        }
    }
}

