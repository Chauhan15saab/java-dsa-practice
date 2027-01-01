package dsa.recursion;

public class reverse_number {
    public static void main(String [] args){
        int n=1528;
        System.out.println(reverse1(n));
        System.out.println(reverse2(n));
    }
    static int sum=0;
    static int reverse1(int n){
        if(n==0)
            return 0;
        int rem=n%10;
        sum=sum*10+rem;
        reverse1(n/10);
        return sum;
    }
    static int reverse2(int n){
        int digits=(int)(Math.log10(n))+1;
        return helper(n,digits);
    }
    private static int helper(int n,int m){
        if(n==0)
            return 0;
        int rem=n%10;
        return rem * (int)(Math.pow(10,m-1))+helper(n/10,m-1);
    }
}
