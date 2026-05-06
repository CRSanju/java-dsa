package PRACTICE;

import java.util.Scanner;

public class p21PivotElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements of the array: ");
        for(int i = 0; i<= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        int result = pivotElement(arr);
        System.out.println(result);

        sc.close();
    }
    public static int pivotElement(int arr[]) {
        int rightSum = 0;
       for(int i  = 0; i <= arr.length - 1; i++) {
        rightSum = rightSum + arr[i];
       }

       int leftSum = 0;

       for(int i = 0; i <= arr.length - 1; i++) {
         rightSum = rightSum - arr[i];

         if(leftSum == rightSum) {
            return i;
         }

         leftSum = leftSum + arr[i];
       }
       return - 1;
    }
}
