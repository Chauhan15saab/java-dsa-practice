package dsa;

public class binary_LEET410 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        int m = 2;
        int max = arr[0];
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > max)
                max = arr[i];
            sum = sum + arr[i];
        }
        System.out.println(split(arr, m, max,sum));
    }

    static int split(int[] ar, int n, int start, int end) {
        while (start < end) {
            int mid = start + (end-start) / 2;
            int i = 0, sum = 0, c = 1;
            for (i = 0; i < ar.length; i++) {
                if (sum + ar[i] <= mid)
                    sum += ar[i];
                else {
                    sum = ar[i];
                    c++;

                }
            }

            if(c<=n)
                end=mid;
            else
                start=mid+1;
        }

        return end;
    }
}
