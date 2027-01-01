package dsa.recursion;

public class GCD_LCM {
    public static void main(String [] args){
        int n=5,m=25;
        System.out.println(GCD(n,m));
        System.out.println(LCM(n,m));
    }
    static int GCD(int n,int m){
        if(n==0)
            return m;
        return GCD((m%n),n);
    }
    static int LCM(int n,int m ){
        return (n*m)/GCD(n,m);
    }
}
