package dsa;

import java.util.*;

public class Subset {
    public static void main(String [] args){
        int []arr={1,4,3,3};
        System.out.println(subset(arr));
        System.out.println(subsetduplicate(arr));
    }
    static List<List<Integer>> subset(int arr[]){
        List<List<Integer>> abc=new ArrayList<>();
        abc.add(new ArrayList<>());
        for(int i=0;i<arr.length;i++){
            int n=abc.size();
            for(int j=0;j<n;j++){
                List<Integer> l = new ArrayList<>(abc.get(j));
                l.add(arr[i]);
                abc.add(l);
            }
        }
        return abc;
    }
    static List<List<Integer>> subsetduplicate(int arr[]){
        List<List<Integer>> abc=new ArrayList<>();
        abc.add(new ArrayList<>());
        int start=0;
        int end =0;
        for(int i=0;i<arr.length;i++){
            start=0;
            if(i>0&&arr[i]==arr[i-1])
                start=end+1;
            end=abc.size()-1;
            int n=abc.size();
            for(int j=start;j<n;j++){
                List<Integer> l = new ArrayList<>(abc.get(j));
                l.add(arr[i]);
                abc.add(l);
            }
        }
        return abc;
    }
}
