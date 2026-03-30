package Loop;
//Q6. Write a program to print alphabets from Z to A
//Ex : output : Alpha : Z , Y , X , ………………, C , B , A
class Sixth {
    public static void main(String [] args){
        char ch ='z';
        while(ch>='a'){
            System.out.println(ch);
            ch--;
        }
    }
}
