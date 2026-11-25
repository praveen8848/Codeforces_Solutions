package CF_900;

import java.util.Scanner;

public class Heapify1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-->0){
            int n = sc.nextInt();
            int[] arr = new int[n];

            for(int i = 0; i<n; i++){
                arr[i] = sc.nextInt();
            }
            // Repeat ~18 times (since 2^18 > 200,000, the longest chain has length <= 18)
            for (int pass = 0; pass < 18; pass++) {
                for (int i = 1; i <= n / 2; i++) {
                    // Using 1-based indexing logic on 0-based array
                    if (arr[i - 1] > arr[2 * i - 1]) {
                        int temp = arr[i - 1];
                        arr[i - 1] = arr[2 * i - 1];
                        arr[2 * i - 1] = temp;
                    }
                }
            }
            boolean found = false;
            for(int i = 0; i<n; i++){
                if(arr[i] != i+1){
                    found = true;
                }
            }
            if(found){
                System.out.println("No");
            }
            else{
                System.out.println("Yes");
            }
        }
    }
}
