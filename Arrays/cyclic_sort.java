package dsa;

import java.util.Arrays;

public class cyclic_sort {
    public static void main(String args[]){
        int []arr={4,2,3,4,1};
        cyclic(arr);
    }
    static void cyclic(int ar[]){
        int i=0;
        while(i<ar.length){
            int c=ar[i]-1;
            if(ar[i]!=ar[c]){
                int t=ar[i];
                ar[i]=ar[c];
                ar[c]=t;
            }
            else{
                i++;
            }
        }
        System.out.println(Arrays.toString(ar));
    }
}
