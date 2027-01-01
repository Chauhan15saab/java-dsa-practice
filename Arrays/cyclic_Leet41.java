package dsa;

import java.util.Arrays;

class cyclic_Leet41{
    public static void main(String arg[]){
        int arr[]={7,8,9,11,12};
        System.out.println(cyclic(arr));
    }
    static int cyclic(int nums[]){
        int i=0;
        while(i<nums.length){
            int c=nums[i]-1;
            if(nums[i]>0 &&nums[i]<nums.length&& nums[i]!=nums[c]){
                int t=nums[i];
                nums[i]=nums[c];
                nums[c]=t;
            }
            else
                i++;
        }
        System.out.println(Arrays.toString(nums));
        for(i=0;i<nums.length;i++){
            if(nums[i]!=i+1){
                return i+1;
            }
        }
        return nums.length+1;
    }
}