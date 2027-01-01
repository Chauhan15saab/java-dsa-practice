package dsa;
import java.util.*;
public class linear_Leet1672 {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int [][]arr=new int[3][2];
        for(int i=0;i<3;i++){
            for(int j=0;j<2;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println(maximumwealth(arr));
    }
    static int maximumwealth(int [][] accounts){
        int max=Integer.MIN_VALUE;
        for(int i=0;i<accounts.length;i++){
            int s=0;
            for(int j=0;j<accounts[i].length;j++){
                s=s+accounts[i][j];
            }if(max<s)
                max=s;
        }


       return max;
        //for(int i=0;i<accounts.length;i++){

    }
}
