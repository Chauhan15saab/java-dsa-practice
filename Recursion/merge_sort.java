package dsa.recursion;

import java.util.Arrays;

public class merge_sort {
    public static void main(String args[]){
        int arr[]={5,4,22,3,2,1,21,18,17};
        int arr2[]={5,4,22,3,2,1,21,18,17};
        arr=mergesort(arr);
        mergesort2(arr2,0,arr2.length);
        System.out.println(Arrays.toString(arr2));
        System.out.println(Arrays.toString(arr));
    }
    static int [] mergesort(int arr[]){
        if(arr.length==1)
            return arr;
        int mid= arr.length/2;
        int left[]=mergesort(Arrays.copyOfRange(arr,0,mid));
        int right[]=mergesort(Arrays.copyOfRange(arr,mid,arr.length));
        return merge(left,right);
    }
    static int [] merge(int [] left,int[] right){
        int i=0;
        int j=0;
        int k=0;
        int mix[]=new int[left.length+right.length];
        while(i<left.length && j<right.length) {
            if (left[i] < right[j]){
                mix[k] = left[i];
                i++;
        }
            else {
                mix[k]=right[j];
                j++;
            }
            k++;
        }
        while(j<right.length){
            mix[k]=right[j];
            k++;
            j++;
        }
        while(i<left.length){
            mix[k]=left[i];
            k++;
            i++;
        }
return mix;
    }
    static void mergesort2(int arr[],int s,int e){
        if(e-s==1)
            return;
        int mid=(s+e)/2;
        mergesort2(arr,0,mid);
        mergesort2(arr,mid,e);
        merge2(arr,s,mid,e);
    }
    static void merge2(int arr[],int s,int m,int e){
        int mix[]=new int[e-s+1];
        int i=s;
        int j=m;
        int k=0;
        while(i<m && j<e){
            if(arr[i]<=arr[j]) {
                mix[k] = arr[i];
                k++;
                i++;
            }
            else
            {
                mix[k]=arr[j];
                j++;
                k++;
            }
        }
        while(j<e){
            mix[k]=arr[j];
            k++;
            j++;
        }
        while(i<m){
            mix[k]=arr[i];
            k++;
            i++;
        }
        for(int l=0;l<mix.length;l++){
            arr[s+l]=mix[l];
        }
    }
}
