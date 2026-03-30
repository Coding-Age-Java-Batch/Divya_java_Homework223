package Loop;

import java.util.Scanner;

//Q25. Write a program to take a number from the user and check whether a
//number is a prime number or not.
//Ex 1 : Input : num = 7 Output : 7 is a Prime Number
//Ex 2: Input : num = 10 Output : 10 is Not a Prime Number
class Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your num:");
        int num = sc.nextInt();
        int i=1;
        int count = 0;
        while (i<=num) {
            if (num % i == 0) {
                count++;
            }
            i++;
        }
            if (count == 2) {
                System.out.print("prime");
            } else {
                System.out.print("not prime");
            }
        }
    }

