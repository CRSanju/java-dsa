package PRACTICE;

import java.util.*;

public class p7InsertionSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array:");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements of the array:");
        for(int i  = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        insertionSort(arr);
        System.out.println(Arrays.toString(arr));

        sc.close();
    }

    public static void insertionSort(int arr[]) {
        for(int i = 1; i <= arr.length - 1; i++) {
            int item = arr[i];
            int j = i - 1;
            while(j >= 0 && arr[j] > item) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = item;
        }
    }
}
