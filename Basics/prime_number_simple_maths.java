package dsa;

public class prime_number_simple_maths {
    public static void main(String[] args){
        int n=20;
        for(int i=1;i<=40;i++){
          if(prime(i)==true)
              System.out.println(i);
        }
    }
    static boolean prime(int n){
        int i=2;
        if(n<=1)
            return false;
        while(i*i<=n){
            if(n%i==0)
                return false;
            i++;
        }
        return true;
    }
}
