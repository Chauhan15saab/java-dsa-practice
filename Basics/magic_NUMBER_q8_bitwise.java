package dsa;

public class magic_NUMBER_q8_bitwise {
    public static void main(String[] args){
        int n=4;
        int a=0;
        int b=5;
        while(n>0){
            int l=n&1;
            n=n>>1;
            a+=l*b;
            b=b*5;
        }
        System.out.println(a);
    }
}
