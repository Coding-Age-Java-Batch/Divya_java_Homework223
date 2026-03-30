package Loop;
//Q21. Write a program to print numbers 1 to 10 but skip whose divisible by 3
//using CONTINUE keyword.
//E.x: Output : 1 , 2 , 4 , 5 , 7 , 8 , 1
class Continue {
    public static void main(String[]args){
        int a=1;
        int b =10;
        while(a<=b){
            if(a%3==0){
                a++;
                continue;
            }
            System.out.println(a);
            a++;
        }

    }

}
