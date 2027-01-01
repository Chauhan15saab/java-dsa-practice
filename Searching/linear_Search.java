package dsa.recursion;

import java.util.ArrayList;

public class linear_Search {
    public static void main(String args[]){
        int arr[]={5,6,4,80,46,65,12,46};
        System.out.println(search(arr,0,46));
        System.out.println(search1(arr,0,46));
        searchALLINDEX(arr,0,46);
        System.out.println(list);
        System.out.println(arraylistsearchALLINDEX(arr,0,46,new ArrayList<>()));
    }
    static boolean search(int arr[],int i,int t){
        if(i==arr.length)
            return false;
            return arr[i]==t || search(arr,i+1,t);
    }
    static int search1(int arr[],int i,int t){
        if(i==arr.length)
            return -1;
        if(t==arr[i])
            return i ;
        else
            return search1(arr,i+1,t);
    }
    static ArrayList<Integer> list=new ArrayList<>();
    static void searchALLINDEX(int arr[],int i,int t) {
        if(i==arr.length)
            return;
        if(arr[i]==t)
            list.add(i);
        searchALLINDEX(arr,i+1,t);
    }
    static ArrayList<Integer> arraylistsearchALLINDEX(int arr[],int i,int t,ArrayList<Integer> list) {
        if(i==arr.length)
            return list;
        if(arr[i]==t)
            list.add(i);
        return arraylistsearchALLINDEX(arr,i+1,t,list);
    }
}
