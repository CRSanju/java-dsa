package PRACTICE;

import java.util.*;
public class p6SelectionSort {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        for(int i  = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        selectionSort(arr);
        System.out.println(Arrays.toString(arr));

        sc.close();
    }

    public static void selectionSort(int arr[]) {
        for(int i = 0; i <= arr.length - 2; i++) {
            int min = arr[i];
            int pos = i;
            for(int j = i + 1; j <= arr.length - 1; j++) {
                if(arr[j] < min) {
                    min = arr[j];
                    pos = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[pos];
            arr[pos] = temp;

        }
    }
    
}
