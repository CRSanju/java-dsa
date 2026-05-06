package PRACTICE;
import java.util.*;

class p2RotateArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the  length  of the array");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the elements of the array");
        for(int i = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the number of times you want to rotate the array: ");
        int k = sc.nextInt();

        rotateArray(arr, k);
        System.out.println(Arrays.toString(arr));

        sc.close();
    }

    public static void reverseArray(int arr[], int start, int end) {
        while(start < end) {
            int temp = arr[start];
             arr[start] = arr[end];
             arr[end] = temp;

            start++;
            end--;
        }
    }

    public static void rotateArray(int arr[], int k) {
        int n = arr.length;
        if(k > n) {
            k = k % n;
        }

        reverseArray(arr, 0, n - 1);
        reverseArray(arr, 0, k - 1);
        reverseArray(arr, k, n - 1);
    }
}