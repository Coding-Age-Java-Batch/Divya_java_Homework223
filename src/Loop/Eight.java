package Loop;
//Q8. Write a program to take the alphabet from the user and print from the user
//input till 'a'.
//Ex: input : alpha = e. output : e d c b a
import java.util.Scanner;
class Eight {
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
                System.out.print("enter your char:");
                char ch=sc.next().charAt(0);
                while(ch>='a'){
                    System.out.println(ch);
                    ch--;
                }
            }
        }
