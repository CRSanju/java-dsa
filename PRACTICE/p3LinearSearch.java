package PRACTICE;

import java.util.*;

public class p3LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the array");
        int a = sc.nextInt();
        int arr[] = new int[a];

        System.out.println("Enter the elements of the array:");
        for(int i  = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("Enter the element you are looking for: ");
        int target = sc.nextInt();

       int result = linearSearch(arr, target);
       System.out.println(result);

       sc.close();
    }

    public static int linearSearch(int arr[],  int target) {
        for(int i = 0; i <= arr.length - 1; i++) {
            if(target == arr[i]) {
                return (i + 1);
            }
        }
        return -1;

    }
}
