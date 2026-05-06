package PRACTICE;

import java.util.Scanner;

public class p18Average {

    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements of the array: ");
        for(int i = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the target");
        int k = sc.nextInt();

        double result = average(arr, k);
        System.out.println(result);

        sc.close();
    }
    public static double average(int arr[], int k) {
        int windSum = 0;
        double average = 0;
        for(int i = 0; i <= k - 1; i++) {
            windSum = windSum + arr[i];
        }

         average = (double)windSum / k;
         double maxAverage = average;

        for(int i = k; i <= arr.length - 1; i++) {
            windSum = windSum - arr[i - k] + arr[i];
            average = (double)windSum / k;
            maxAverage = Math.max(maxAverage, average);
        }
      return maxAverage;
    }
}
