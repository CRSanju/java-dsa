package PRACTICE;

import java.util.Scanner;

public class p14FrequencyElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length  of the array:");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the element you want frequency of:");
        int element = sc.nextInt();
        int count = 0;
        for(int i  = 0; i <= arr.length - 1; i++) {
            if(arr[i] == element) {
                count++;
            }
        }

        System.out.println(count);

        sc.close();
    }
}
