

import java.util.Scanner;

public class random {
    public static void main(String[] args) {
         Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length  of the array:");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        int max = Integer.MIN_VALUE;
        int secondMax = Integer.MIN_VALUE;
        int count = 0;

        for(int i  = 0; i <= arr.length - 1; i++) {
            int num = arr[i];

            if(num == max) {
                continue;
            }

            if(num > max) {
                secondMax = max;
                max = num;
                count++;
            } else if (num > secondMax) {
                secondMax = num;
                count++;
            }
        }

        if(count >= 2) {
        System.out.println(secondMax);
        } else {
            System.out.println(max);
        }

        sc.close();
    }
}
