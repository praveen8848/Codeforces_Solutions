

import java.util.Scanner;

public class Array {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while(t-->0){
            int n = sc.nextInt();
            int[] arr = new int[n];
            for(int i = 0; i<n; i++){
                arr[i] = sc.nextInt();
            }


            for(int i = 0; i<n; i++){
                int greater = 0;
                int small = 0;
                for(int j = i+1;j<n; j++){
                    if(arr[j]>arr[i]){
                        greater++;
                    }
                    else if(arr[j]<arr[i]){
                        small++;
                    }
                }
                if(greater>small){
                    arr[i] = greater;
                }
                else{
                    arr[i] = small;
                }
            }

            for(int i = 0; i<n; i++){
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
