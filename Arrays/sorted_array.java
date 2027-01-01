package dsa.recursion;

public class sorted_array {
    public static void main(String args[]){
        int arr[]={1,2,8,4,5,6,7};
        System.out.println(sorted(arr,0));
    }
    static boolean sorted(int arr[],int i){
        if(i==arr.length-1)
            return true;
        return arr[i]<arr[i+1] && sorted(arr,i+1);
    }
}
