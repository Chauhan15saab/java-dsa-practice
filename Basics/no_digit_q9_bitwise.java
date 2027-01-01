package dsa;

public class no_digit_q9_bitwise {
    public static void main(String [] args){
        int n=10;
        int a=(int)(Math.log(n)/Math.log(2))+1;
        System.out.println(a);
        int c=0;
        while(n>0){
            int l=n&1;
            n=n>>1;
            c++;
        }
        System.out.println(c);
    }
}
