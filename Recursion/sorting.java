package dsa.recursion;

import java.util.Arrays;

public class sorting {
    public static void main(String[] args) {
        int arr[] = {5, 3, 6, 4, 21, 1};
        int arr2[]={5,3,6,4,21,22,1,2,5};
        bubble(arr, 5, 0);
        selection(arr2,9,0,0);
        System.out.println(Arrays.toString(arr));
        System.out.println(Arrays.toString(arr2));

    }

   static  void bubble(int arr[], int n, int m) {
        if (n == 0)
            return;
        if (m < n) {
            if (arr[m] > arr[m + 1]) {
                int t = arr[m];
                arr[m] = arr[m + 1];
                arr[m + 1] = t;
            }
            bubble(arr, n, m+1);
        }
        else
            bubble(arr, n-1, 0);
    }
    static void selection(int arr[],int n,int m,int max){
        if(n==0)
            return ;
        if(m<n){
            if(arr[m]>arr[max])
                selection(arr,n,m+1,m);
            else
                selection(arr,n,m+1,max);
        }
        else{
            int t=arr[max];
            arr[max]=arr[n-1];
            arr[n-1]=t;
            selection(arr, n-1, 0, 0);
        }

    }

}