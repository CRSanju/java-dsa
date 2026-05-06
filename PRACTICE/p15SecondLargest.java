package PRACTICE;

import java.util.*;

public class p15SecondLargest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length  of the array:");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        for (int i = 0; i <= arr.length - 1; i++) {
            if (arr[i] > max) {
                secondMax = max;
                max = arr[i];
            } else if(arr[i] != max && arr[i] > secondMax) {
                secondMax = arr[i];
            }
        }
        System.out.println("Second Largest" +  secondMax);

        sc.close();
    }

}
