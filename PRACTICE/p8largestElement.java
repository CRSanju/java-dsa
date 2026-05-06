package PRACTICE;

import java.util.*;

public class p8largestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array:");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements:");
        for(int i  = 0; i <= arr.length  - 1; i++) {
           arr[i] = sc.nextInt();
        }

        System.out.println("The largest element in the array is: ");
        int max = arr[0];
        for(int i = 1; i <= arr.length - 1; i++) {
            if(arr[i] > max) {
                max = arr[i];
            }
        }
        System.out.println(max);

        sc.close();
    }

}
