package dsa.recursion;
public class sum_of_digit {
    public static void main(String [] args){
        int n=435;
        System.out.println(sum_digit(n));
        System.out.println(product_digit(n));
    }
    static int sum_digit(int n){
        if(n==0)
            return 0;
        return (n%10)+sum_digit(n/10);
    }
    static int product_digit(int n){
        if(n%10==n)
            return n;
        return (n%10)*product_digit(n/10);
    }
}
