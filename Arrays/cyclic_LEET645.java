package dsa;
import java.util.*;
public class cyclic_LEET645 {
    public static void main(String args[]){
        int arr[]={4,3,2,7,8,2,3,1};

        System.out.println(Arrays.toString(findErrorNums(arr)));
    }
static  int[] findErrorNums(int[] nums) {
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
    for(int j=0;j<nums.length;j++){
        if(nums[j]!=j+1){
            return new int []{nums[j],j+1};
        }
    }
    return new int []{-1,-1};
}
}
