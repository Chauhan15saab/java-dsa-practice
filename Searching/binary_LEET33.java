package dsa;
import java.util.*;
public class binary_LEET33 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int [] arr={1,3};
        int tar=3;
        System.out.println(binary(arr,tar));
    }
    static int binary(int [] ar,int t){
        int lb=0,p=-1,ub=ar.length-1;
        while(lb<=ub){
            int mid=lb+(ub-lb)/2;
            if(mid<ub && ar[mid]>ar[mid+1]) {
                p = mid;
            break;
            }
            if(mid>lb && ar[mid]<ar[mid-1]) {
                p = mid - 1;
                break;
            }
           if(ar[lb]>=ar[mid])
                ub=mid-1;
            else
                lb=mid+1;
        }
        /*for a a arrray having non distict element
        if(arr[mid]==arr[lb]==arr[ub]
        {
        if(arr[start]>arr[start+1]
        return start;
        start++;
        if(arr[end]<arr[end-1])
        return end-1;
        end--;
        else if(arr[start<arr[mid]|| arr[start]==arr[mid]&&arr[mid]>arr[end]
        start=mid+1;
        else
        end=mid-1;


        */

        if(p==-1)
            return (binary2(ar,t,0,ar.length-1));
        else {
            int k = binary2(ar, t, 0, p);
            if (k == -1)
                k = binary2(ar, t, p + 1, ar.length-1);
            return k;
        }

    }
    static int binary2(int arr[],int target,int lb,int ub){
        int mid;
        while(lb<=ub){
            mid=lb+(ub-lb)/2;
            if(target<arr[mid])
                ub=mid-1;
            else if(target>arr[mid])
                lb=mid+1;
            else
                return mid;
        }
        return -1;
    }

}
