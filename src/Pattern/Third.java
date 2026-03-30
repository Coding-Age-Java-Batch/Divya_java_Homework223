package Pattern;

import java.util.Scanner;

//a b c
//d e f
//f h i
class Third {
    public static void main(String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("enter your num:");
        int num=sc.nextInt();

        char ch ='a';
        for (int i=0; i<num ;i++){
            for (int j =0; j<num ; j++){
                System.out.print(ch++);
            }
            System.out.println();
        }
    }
}
