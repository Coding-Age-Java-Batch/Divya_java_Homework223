package Pattern;

import java.util.Scanner;

// * # * # *
//* # * # *
//* # * # *
//* # * # *
 class First {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("enter your num:");
        int num=sc.nextInt();
        int count = 0;
        for (int i = 0; i <= num; i++) {
            for (int j = 0; j <= num; j++) {
                if (j % 2 == 0) {
                    System.out.print("*");
                } else {
                    System.out.print("#");
                }
            }
            System.out.println();
        }

    }
}
