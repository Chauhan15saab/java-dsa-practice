package dsa;
import java.util.*;
public class arraylinear_min {
    public static void main(String []args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int[n];
        for(int i=0;i<n;i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println(search(arr));
    }
    static int search(int ar[]){
        if(ar.length==0)
            return Integer.MAX_VALUE;
        int min=ar[0];
        for(int i=0;i<ar.length;i++){
            if(ar[i]<min)
                min=ar[i];
        }
        return min;
    }
}
