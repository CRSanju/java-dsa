package PRACTICE;

import java.util.Scanner;

public class p16ThirdLargest {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length  of the array:");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        thirdMax(arr);

        sc.close();

    }

    public static void thirdMax(int arr[]) {
        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        int thirdMax =  Integer.MIN_VALUE;
        for(int i = 0; i <= arr.length - 1; i++) {
            if(arr[i] > max) {
                thirdMax = secondMax;
                secondMax = max;
                max = arr[i];
            } else if(arr[i] != max  &&  arr[i] > secondMax) {
                thirdMax = secondMax;
                secondMax = arr[i];
            } else if(arr[i] != max && arr[i] != secondMax && arr[i] > thirdMax) {
                thirdMax = arr[i];
            }
        }
        System.out.println(thirdMax);

    }
    
}
