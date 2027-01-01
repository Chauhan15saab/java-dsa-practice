package dsa;
import java.util.*;
public class binary_LEET34 {
    public static void main(String []args)
    {
        Scanner sc=new Scanner(System.in);
        int arr[]={1,3,3,4,4,4,4,5};
        System.out.println(Arrays.toString(search(arr,4)));
    }
    static int[] search(int ar[],int target){
        int ans[]={-1,-1};
        int start=binary(ar,target,true);
        int end=binary(ar,target,false);
        ans[0]=start;
        ans[1]=end;
        return ans;
    }
    static int binary(int arr[],int tar,boolean b){
        int ans=-1;
        int start=0;
        int end=arr.length-1;
        while(start<=end){
            int mid = start + (end - start) / 2;
            if(tar<arr[mid])
                end=mid-1;
            else if(tar>arr[mid])
                start=mid+1;
            else{
                ans=mid;
                if(b)
                    end=mid-1;
                else
                    start=mid+1;
            }
        }
        return ans;
    }

}
