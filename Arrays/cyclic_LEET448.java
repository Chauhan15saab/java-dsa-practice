package dsa;

import java.util.ArrayList;
import java.util.Arrays;

public class cyclic_LEET448 {
    public static void main(String args[]){
        int arr[]={4,3,2,7,8,2,3,1};
        cyclic(arr);
    }
    public static void cyclic(int nums[]){
        int i=0;
        while(i<nums.length){
            int c=nums[i]-1;
            if(nums[i]!=nums[c]){
                int t=nums[i];
                nums[i]=nums[c];
                nums[c]=t;
            }
            else
                i++;
        }
        ArrayList<Integer> l=new ArrayList<>();
        for(i=0;i<nums.length;i++){
            if(nums[i]!=i+1)
                l.add(i+1);
        }
        System.out.println(l);
        System.out.println(Arrays.toString(nums));
    }
}
