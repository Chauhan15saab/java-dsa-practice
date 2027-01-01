package dsa;
import java.util.*;
public class binary_2Dques1 {
    public static void main(String args[]){
        int [][] arr={{10,20,30,40},{15,23,35,43},{25,28,39,45},{35,37,42,50}};
        int target=50;
        int ar[][];
        System.out.println(Arrays.toString(binary(arr,target)));
    }
    static int[] binary(int ar[][],int t){
        int l=ar.length,b=ar[1].length;
        int r=0,c=b-1;
        int ub1=0,ub2=l-1;
        while(r<l&&c>0){
            //arr[0][l-1]
            if(ar[r][c]==t) {
                return new int[]{r,c};
            }
            else if(ar[r][c]<t)
                r++;
            else
                c--;
        }
        return new int[]{-1,-1};
    }
}
