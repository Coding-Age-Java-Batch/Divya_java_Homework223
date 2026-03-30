package Pattern;

import java.util.Scanner;

//a
//b c
//6 d e f
class Sixth {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.print("enter your num:");
        int num=sc.nextInt();
        char ch='a';
        for(int i =0; i <= num ; i++){
            for(int j = 0 ;j < i ; j++){
                System.out.print(ch++);
            }
            System.out.println();
        }
    }
}
