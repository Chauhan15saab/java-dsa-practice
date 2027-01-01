package dsa;
import java.util.*;
public class practice {
    public static void main(String args[]){
        int[] arr={5,25,75};
        int t=100;
        System.out.println(Arrays.toString(twoSum(arr,t)));
    }
        public static int[] twoSum(int[] numbers, int target) {
            int ub=binary(numbers,target);
            if(ub==-1)
                ub=numbers.length-1;
            int sum,n=1,i=0;
            while(n<=ub){
                sum=numbers[i]+numbers[n];


                if(sum==target)
                    return new int []{i+1,n+1};
                if(n==ub)
                {
                    i++;
                    n=i+1;
                }
                n++;
            }
            return new int []{-1,-1};
        }
        static int binary(int[] arr,int t){
            int lb=0,ub=arr.length-1;
            int ans=-1;
            while(ub>=lb)
            {
                int mid=lb+(ub-lb)/2;
                if(arr[mid]>t){
                    ans=mid;
                    ub=mid-1;
                }

                else
                    lb=mid+1;
            }
            System.out.println(ans);
            return ans;
        }
    }

