package PRACTICE;
import java.util.*;

class p1GreatestTwo {
    public static void main(String[] args) {
        Scanner sc =  new Scanner(System.in);

        System.out.println("Enter the first number:");
        int a = sc.nextInt();

        System.out.println("Enter the second number:");
        int b = sc.nextInt();

        if(a == b) {
            System.out.println("both the number are same");
        } else if(a > b) {
            System.out.println(a + " is greatest");
        } else {
            System.out.println(b + " is greatest");
        }

        sc.close();
    }
}