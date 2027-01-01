package dsa.recursion;

import java.util.Arrays;

public class Quick_Sort {
    public static void main(String [] args){
        int arr[]={5,4,2,20,27,13,17,2,1};
        quick(arr,0,arr.length-1);
        System.out.println(Arrays.toString(arr));
    }
    static void quick(int arr[],int low,int high){
        if(low>=high)
            return;
        int s=low;
        int e=high;
        int m=s+(e-s)/2;
        int p=arr[m];
        while(s<=e){
            while(arr[s]<p)
                s++;
            while(arr[e]>p)
                e--;
            if(s<=e){
                int t=arr[s];
                arr[s]=arr[e];
                arr[e]=t;
                s++;
                e--;
            }
        }
        quick(arr,low,e);
        quick(arr,s,high);
    }
}
