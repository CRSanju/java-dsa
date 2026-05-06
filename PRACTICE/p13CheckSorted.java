package PRACTICE;

import java.util.Scanner;

public class p13CheckSorted {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length  of the array:");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        boolean sorted = true;
        for(int i = 0; i <= arr.length - 2; i++) {
            if(arr[i] > arr[i + 1]) {
                sorted = false;
                break;
            } 
        }

        if(sorted) {
            System.out.println("Array is sorted");
        } else {
            System.out.println("Array is not sorted");
        }

        sc.close();
    }
}
