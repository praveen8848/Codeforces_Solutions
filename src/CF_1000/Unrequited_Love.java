

import java.util.HashMap;
import java.util.Scanner;

public class Unrequited_Love {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = sc.nextInt();
            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextLong();
            }

            int m = n - 4; // Total number of valid triads
            long[] love = new long[m];
            for (int i = 0; i < m; i++) {
                love[i] = a[i] + a[i + 2] - a[i + 4];
            }

            HashMap<Long, Integer> freq = new HashMap<>();
            long ans = 0;

            for (int i = 0; i < m; i++) {
                long cur = love[i];
                int validMatches = freq.getOrDefault(cur, 0);

                // Exclude overlapping offsets (distance 2 and distance 4)
                if (i >= 2 && love[i - 2] == cur) {
                    validMatches--;
                }
                if (i >= 4 && love[i - 4] == cur) {
                    validMatches--;
                }

                ans += validMatches;
                freq.put(cur, freq.getOrDefault(cur, 0) + 1);
            }

            out.append(ans).append('\n');
        }

        System.out.print(out);
    }
}
