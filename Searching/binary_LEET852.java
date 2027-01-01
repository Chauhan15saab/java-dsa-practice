package dsa;
import java.util.*;
public class binary_LEET852// and 162
{public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int []arr={2,5,6,8,9,8,3,2,1};

        System.out.println("fs");
        System.out.println(binary(arr));

    }
    static int binary(int [] ar){
        int lb=0,ub=ar.length-1;
        while (lb<ub){
            int mid=lb+(ub-lb)/2;
            if(ar[mid]>ar[mid+1]){
                ub=mid;
            }
            else// (ar[mid]<ar[mid+1])
                lb=mid+1;
        }
        return ar[lb];
    }

}