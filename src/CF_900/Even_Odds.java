

import java.util.Scanner;

public class Even_Odds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n = sc.nextLong();
        long k = sc.nextLong();
        long kth = 0;
        if(n%2 != 0) {
            if(k<= n/2+1){
                kth = 1 + (k-1)*2;
            }
            else{
                k -= n/2+1;
                kth = 2 + (k-1)*2;
            }
        }
        else{
            if(k<= n/2){
                 kth = 1 + (k-1)*2;
            }
            else{
                k -= n/2;
                kth = 2 + (k-1)*2;
            }
        }
        System.out.println(kth);
    }
}
