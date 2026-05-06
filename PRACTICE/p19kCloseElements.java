package PRACTICE;
import java.util.*;

public class p19kCloseElements {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array: ");
        int n = sc.nextInt();
        int[]  arr = new int[n];

        System.out.println("Enter the elements of the array: ");
        for(int i = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the k elements you need to find: ");
        int k = sc.nextInt();

        System.out.println("Enter the target in the array");
        int target = sc.nextInt();

        int left = 0;
        int right = arr.length - 1;
        int windowSize = right - left + 1;
        while(windowSize > k) {
            int leftdis = Math.abs(arr[left] - target);
            int rightdis = Math.abs(arr[right] - target);

            if(leftdis > rightdis) {
                left++;
            } else {
                right--;
            }

            windowSize = right - left + 1;
        }

        int[] result  = new int[k];
        int index = 0;

        for(int i  = left; i <= right; i++) {
            result[index++] = arr[i];
        }

        System.out.println("The k closest elements are:");
        for(int i  = 0; i <= result.length - 1; i++) {
            System.out.println(result[i] + " ");
        }

        sc.close();
    }
    
}
