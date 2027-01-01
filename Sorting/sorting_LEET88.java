package dsa;
import java.util.*;
public class sorting_LEET88 {
    public static void main(String args[]){
        int []arr1={1,2,3,0,0,0};
        int []arr2={2,5,6};
        merge(arr1,arr2,3,3);
    }
    static void merge(int []arr1,int []arr2,int n,int m){
        int i=n-1,j=m-1,k=n+m-1;
        while(j>=0){
            if(i>=0 && arr1[i]>arr2[j])
                arr1[k--]=arr1[i--];
            else
                arr1[k--]=arr2[j--];
        }
        System.out.println(Arrays.toString(arr1));
    }
}
