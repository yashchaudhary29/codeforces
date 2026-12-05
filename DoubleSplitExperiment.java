import java.io.*;
import java.util.*;

public class DoubleSplitExperiment {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        int t = Integer.parseInt(br.readLine().trim());
        while (t-- > 0){
            int n = Integer.parseInt(br.readLine().trim());
            long[] a = new long[n + 1];
            String[] parts = br.readLine().trim().split("\\s+");
            for (int i = 1; i <= n; i++) a[i] = Long.parseLong(parts[i - 1]);
            long[] pref = new long[n + 1];
            for (int i = 1; i <= n; i++) pref[i] = pref[i - 1] + a[i];
            long total = pref[n];
            long T = total + 1;
            long ans = 0;
            if (T != 0) {
                HashMap<Long, Long> freq = new HashMap<>();
                for (int j = 1; j <= n - 1; j++) {
                    freq.put(pref[j], freq.getOrDefault(pref[j], 0L) + 1);
                }
                for (int i = 1; i <= n - 2; i++) {
                    long c = freq.get(pref[i]);
                    if (c == 1) freq.remove(pref[i]);
                    else freq.put(pref[i], c - 1);

                    long X = pref[i] + 1;
                    if (X != 0 && T % X == 0) {
                        long Y = T / X;
                        long needPref = total - Y + 1;
                        ans += freq.getOrDefault(needPref, 0L);
                    }
                }
            } else {
                long totalPairs = 1L * (n - 1) * (n - 2) / 2;
                long bad = 0;
                long goodI = 0; 
                for (int j = 1; j <= n - 1; j++) {
                    if (j > 1 || true) {
                    }
                    if (pref[j] != 0) {
                        bad += goodI;
                    }
                    if (pref[j] != -1) goodI++;
                }
                ans = totalPairs - bad;
            }
            out.append(ans).append('\n');
        }
        System.out.print(out);
    }
}
