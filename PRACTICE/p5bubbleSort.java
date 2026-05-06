package PRACTICE;

import java.util.*;

public class p5bubbleSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length  of the array");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements of the array:");
        for(int i = 0; i <= arr.length - 1; i++) {
           arr[i] = sc.nextInt();
        }

        bubbleSort(arr);
        System.out.println(Arrays.toString(arr));

        sc.close();
    }

    public static void bubbleSort(int arr[]) {
        for(int i = 0; i <= arr.length - 2; i++) {
            for(int j = 0; j <= arr.length - 2 - i; j++) {
                if(arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}
