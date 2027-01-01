package dsa;

import java.util.Scanner;

public class Unique_number_2_bitwise {
    public static void main(String args[]){
        int arr[]={2,3,4,1,2,1,3,6,4};
        int n=0;
        for(int i=0;i<arr.length;i++){
            n=n^arr[i];
        }
        System.out.println(n);
    }
}
