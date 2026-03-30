package Pattern;

import java.util.Scanner;

//1 2 3
//4 5 6
//7 8 9
class Second {
    public static void main(String[]args){
        Scanner sc = new Scanner (System.in);
        System.out.print("enter your num:");
        int num=sc.nextInt();

        int count=1;
        for(int i = 0 ; i < num ; i++){
            for (int j =0 ; j<num ; j++){
                System.out.print(count++);

            }
            System.out.println();
        }
    }
}
