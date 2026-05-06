package PRACTICE;

import java.util.*;

public class p4BinarySearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the  elements of the array");
        for(int i  = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the element you are looking for: ");
        int target = sc.nextInt();

        int result = binarySearch(arr, target);
        System.out.println(result);

        sc.close();
    }

    public static int binarySearch(int arr[], int k) {
        int start = 0;
        int end = arr.length - 1;
        while(start <= end) {
            int mid = (start + end)/2;
            if(k == arr[mid]) {
                return (mid + 1);
            } else if(k > arr[mid]) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }
        }

        return -1;
    }
}
