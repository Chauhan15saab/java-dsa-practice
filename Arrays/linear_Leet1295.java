package dsa;
import java.util.*;
public class linear_Leet1295 {
    public void main(String []args){
        Scanner sc=new Scanner(System.in);
        int []arr=new int[4];
        for(int i=0;i<4;i++){
            arr[i]=sc.nextInt();

        }
        System.out.println(number(arr));
    }
    static int number(int[] nums){
        int count=0;
        for(int num:nums){
            if(even(num)==true)
                count++;
        }
        return count;
    }
    static boolean even(int n){
        int c=0;
       /* while(n>0){
            c++;   BELOW LINE c=(int)(Math.log10(n))+1; WILL WORK LIKE THIS WHILE LOOP
            n=n/10;
        } */
        c=(int)(Math.log10(n))+1;


        if(c%2==0) {
            System.out.println(true);
            return true;
        }
        else
            return false;
    }
}
