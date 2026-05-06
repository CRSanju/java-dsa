package PRACTICE;

import java.util.Scanner;

public class p22MaxAltitude {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         System.out.println("Enter the length of the array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements of the array: ");
        for(int i = 0; i<= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        int result = largestAltitude(arr);
        System.out.println(result);

       sc.close();
    }
    public static int largestAltitude(int gain[]) {
        int current = 0;
        int maxAltitude = 0;
        for(int i = 0; i <= gain.length - 1; i++) {
            current = current +  gain[i];
            maxAltitude = Math.max(current, maxAltitude);
        }

        return maxAltitude;
    }
    
}
