

import java.util.Scanner;

public class Kefa_and_First_Steps {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int  n = sc.nextInt();
        int[] arr = new int[n];
        int maxx = Integer.MIN_VALUE;
        int count = 1;
        for(int i = 0; i<n; i++){
            arr[i] = sc.nextInt();
            int last = arr[i];
            if(i>0 && last >= arr[i-1]){
                count++;
            }
            else{
                count = 1;
            }
            maxx = Math.max(maxx, count);
        }
        System.out.println(maxx);
    }
}
