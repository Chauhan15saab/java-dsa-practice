package dsa;

import java.util.Arrays;

public class LEET_1331 {
    public static void main(String args[]){
        int arr[]={37,12,28,9,100,56,80,5,12};
        System.out.println(Arrays.toString(arrayRankTransform( arr)));
    }
    static int[] arrayRankTransform(int[] arr){
        int[] ar=new int[arr.length];
        for(int j=0;j<arr.length;j++){
            ar[j]=arr[j];
        }
        Arrays.sort(ar);
        for(int i=0;i<arr.length;i++){
            int n=binary(ar,arr[i]);
            int rank = 1;
            for (int j = 1; j <= n; j++) {
                if (ar[j] != ar[j - 1]) rank++;
            }
            arr[i] = rank;
        }
        return arr;
    }
    static int binary(int []num,int target){
        int lb=0, ans=0,mid=0,ub=num.length-1;
        while(lb<=ub) {
            mid = lb + (ub - lb) / 2;
            if (target < num[mid])
                ub = mid - 1;
            else if (target > num[mid])
                lb = mid + 1;
            else {
                ans=mid;
                ub=mid-1;
            }
        }
        return ans;
    }
}
