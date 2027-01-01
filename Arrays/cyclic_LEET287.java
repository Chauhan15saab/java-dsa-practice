package dsa;

import java.util.Arrays;

public class cyclic_LEET287 {
    public static void main(String args[]){
        int arr[]={4,3,2,3,1};
        cyclic(arr);
    }
    static void cyclic(int nums[]){
        int i=0;
        while (i<nums.length){
        int c=nums[i]-1;
        if(nums[c]!=nums[i]){
            int t=nums[i];
            nums[i]=nums[c];
            nums[c]=t;
        }
        else
        i++;
        }
        System.out.println(nums[nums.length-1]);
    }
}
