package Method;

import java.util.Scanner;

class Swap {
    void swap(int a , int b){
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("after swap no:"+a +" " +b);
    }
    public static void main(String[] args) {
        Swap ac =new Swap();

        Scanner sc = new Scanner(System.in);


        System.out.println("first num:");
        int a = sc.nextInt();
        System.out.println("sec num:");
        int b =sc.nextInt();
        System.out.println("before swap:"+a +" " +b);
        ac.swap(a,b);

    }
}