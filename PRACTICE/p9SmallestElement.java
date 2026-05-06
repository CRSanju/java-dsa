package PRACTICE;
import java.util.*;
public class p9SmallestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length  of the array:");
        int n = sc.nextInt();
        int arr[] = new int[n];

        System.out.println("Enter the elements of the array: ");
        for(int i = 0; i <= arr.length - 1; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("The smallest element in the array is:");
        int min = arr[0];
        for(int i = 1; i <= arr.length - 1; i++) {
            if(arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println(min);
        
        sc.close();
    }
    
}
