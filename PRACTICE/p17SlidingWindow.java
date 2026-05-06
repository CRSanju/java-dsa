package PRACTICE;

import java.util.*;

public class p17SlidingWindow {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements of the array: ");
        for(int i = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the target");
        int k = sc.nextInt();

        int result = maxSum(arr, k);
        System.out.println(result);

        sc.close();
    }
    public static int maxSum(int arr[], int k) {
        int winSum = 0;
        int maxSum = Integer.MIN_VALUE;
        for(int i = 0; i <= k - 1; i++) {
            winSum = winSum + arr[i];
        }

        maxSum = winSum;
        
        for(int i = k; i <= arr.length - 1; i++) {
            winSum = winSum - arr[i - k] + arr[i];
            maxSum = Math.max(maxSum, winSum);
        }
        return maxSum;
    }
}
