package dsa.recursion;

public class count_zero {
    public static void main(String [] args){
        int n=10;
        System.out.println(count(n));
    }
    static int count(int n){
        return helper(n,0);
    }
    private static int helper(int n,int m){
        if(n==0)
            return m;
        if(n%10==0)
            return helper((n/10) , m+1);
        else
            return helper(n/10,m);
    }
}
