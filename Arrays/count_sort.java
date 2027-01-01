package dsa;

import java.util.*;


public class count_sort {
    public static void count(int [] arr){
        if(arr==null||arr.length<=1)
            return;
        int max=arr[0];
        for(int num:arr){
            if(num>max)
                max=num;
        }
        int countArr[]=new int[max+1];
        for(int num:arr){
            countArr[num]++;
        }
        int j=0;
        for(int i=0;i<countArr.length;i++){
            while(countArr[i]>0){
                arr[j]=i;
                j++;
                countArr[i]--;
            }
        }
    }
    public static void countHash(int arr[]){
        if(arr==null||arr.length<=1){
            return;
        }
        int max=arr[0];
        int min=arr[0];
        for(int n:arr){
            if(n>max)
                max=n;
            if(n<min)
                min=n;
        }
        Map<Integer,Integer> countMap=new HashMap<>();
        for(int n:arr){
            countMap.put(n,countMap.getOrDefault(n,0)+1);
        }
        int j=0;
        for(int i=min;i<=max;i++){
            int count=countMap.getOrDefault(i,0);
            for(int k=0;k<count;k++){
                arr[j]=i;
                j++;
            }
        }
    }
    public static void main(String[] args) {
        int arr[]={6,3,10,9,2,4,9,7};
        countHash(arr);
        System.out.println(Arrays.toString(arr));
    }
}
