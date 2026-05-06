public class Sum {

    public static void main(String[] args) {
        int arr[] = {10, 20, 30 ,40 , 50, 60};
        int sum = 0;
        for(int i  = 0; i <= arr.length - 2; i++) {
            int j = i + 1;
            sum = arr[i] + arr[j];
            System.out.println(sum);
        }

    }
    
}
