package dsa.recursion;
public class BS {
    public static void main(String args[]) {
    int arr[]={1,2,3,4,5,6,7,8};
    int t=5;
    int e=arr.length;
        System.out.println(binary(arr,t,0,e));

    }
    static int binary(int []arr,int target,int start,int end){
     if(start>end)
         return -1;
     int mid=start+(end-start)/2;
     if(arr[mid]==target)
         return mid;
     else if(target>arr[mid])
         return binary(arr,target,mid+1,end);
     else
         return binary(arr,target,start,mid-1);
    }
}
