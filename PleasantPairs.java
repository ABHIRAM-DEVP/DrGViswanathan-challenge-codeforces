import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class PleasantPairs{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;

        int t = Integer.parseInt(line.trim());
        StringBuilder out = new StringBuilder();
        StringTokenizer st = null;

        while (t-- > 0) {
            while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());

            int[] a = new int[n + 1];
            int maxVal = 2 * n;
            int[] pos = new int[maxVal + 1];
            Arrays.fill(pos, -1);

            for (int i = 1; i <= n; i++) {
                while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                a[i] = Integer.parseInt(st.nextToken());
                if (a[i] <= maxVal) {
                    pos[a[i]] = i;
                }
            }

            long ans = 0;
            for (int j = 1; j <= n; j++) {
                long aj = a[j];
                for (long mult = aj; mult <= maxVal; mult += aj) {
                    long i = mult - j;
                    if (i >= 1 && i < j) {
                        long need = mult / aj;
                        if (need <= maxVal) {
                            int idx = pos[(int) need];
                            if (idx != -1 && idx < j && (long) a[idx] * aj == (long) idx + j) {
                                ans++;
                            }
                        }
                    }
                }
            }

            out.append(ans).append('\n');
        }

        System.out.print(out);
    }
}
