package dsa.recursion;

public class dice {
    public static void main(String args[]){
        dicecom("",4);
    }
    static void dicecom(String p,int n){
        if(n==0){
            System.out.println(p);
            return;
        }
        for(int i=1;i<=6 && i<=n;i++){
            dicecom(p+i,n-i);
        }
    }
}
