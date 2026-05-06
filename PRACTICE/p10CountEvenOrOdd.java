package PRACTICE;

import java.util.Scanner;

public class p10CountEvenOrOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length  of the array:");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        int countEven = 0;
        int countOdd = 0;
        for (int i = 0; i <= arr.length - 1; i++) {
            if (arr[i] % 2 == 0) {
                countEven++;
            } else if (arr[i] % 2 != 0) {
                countOdd++;
            }
        }

        System.out.println(countEven);
        System.out.println(countOdd);

        sc.close();
    }
}
