package dsa;

public class prime_byseive {
    public static void main(String args[]){
        int n=38;
        boolean arr[]=new boolean[n+1];
        for(int i=2;i*i<=n;i++){
            if(arr[i]==false){
                for(int j=i*2;j<=n;j+=i){
                    arr[j]=true;
                }
            }
        }
        for(int i=2;i<=n;i++){
            if(arr[i]==false)
                System.out.println(i);
        }
    }
}
