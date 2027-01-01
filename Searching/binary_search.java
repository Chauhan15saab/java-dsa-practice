package dsa;
import java.util.*;
public class binary_search {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int arr[]={5,6,7,8,20,66,345};
        System.out.println(binary(arr,66));
    }
    static int binary(int arr[],int target){
        int lb=0,mid=0,ub=arr.length-1;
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
