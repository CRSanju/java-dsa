package PRACTICE;

import java.util.Arrays;
import java.util.Scanner;

public class p12ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length  of the array:");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        int brr[] = new int[arr.length];
        int j = arr.length - 1;
        for(int i  = 0; i < arr.length; i++) {
             brr[j] = arr[i];
             j--;
        }

        System.out.println(Arrays.toString(brr));
        sc.close();
    }

}
