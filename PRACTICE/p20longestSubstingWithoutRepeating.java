package PRACTICE;

import java.util.*;

public class p20longestSubstingWithoutRepeating {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string: ");
        String s = sc.next();

        int result = longest(s);
        System.out.println(result);

        sc.close();
    }
    public static int longest(String s) {
        int left = 0;
        int maxLength = 0;
        boolean seen[] = new boolean[256];
        for(int right  = 0; right <= s.length() - 1; right++) {
            char ch = s.charAt(right);

            while(seen[ch]) {
                seen[s.charAt(left)] = false;
                left++;
            }
            seen[ch]  = true;
            int windowSize = right -  left + 1;
            maxLength = Math.max(maxLength, windowSize);
        }

        return maxLength;
    }
    
}
