import java.util.*;

class revereString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the string");
        String s = sc.next();
        char arr[] = s.toCharArray();

        for(int start = 0; start <= arr.length - 1; start++) {
          for(int end = arr.length - 1; end >= 0; end--) {
            if(arr[start] == 'a' || arr[start] == 'e' || arr[start] == 'i' || arr[start] == 'o' || arr[start] == 'u') {
               if(arr[end] == 'a' || arr[end] == 'e' || arr[end] == 'i' || arr[end] == 'o' || arr[end] == 'u') {
                char temp = arr[start];
                arr[start] = arr[end];
                arr[end] = temp;

                break;
               }
            }
          }
        }

        System.out.println(new String(arr));
        
        sc.close();
    }
}