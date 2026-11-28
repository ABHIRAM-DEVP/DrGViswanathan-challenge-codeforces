import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class newfile{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;
        int t = Integer.parseInt(line.trim());
        StringBuilder out = new StringBuilder();
        StringTokenizer st = null;
        while (t-- > 0) {
            while (st == null || !st.hasMoreTokens()) {
                String l = br.readLine();
                if (l == null) break;
                st = new StringTokenizer(l);
            }
            long n = Long.parseLong(st.nextToken());

            while (st == null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            int m = Integer.parseInt(st.nextToken());
            long[] a = new long[m];
            for (int i = 0; i < m; i++) {
                while (st == null || !st.hasMoreTokens()) {
                    st = new StringTokenizer(br.readLine());
                }
                a[i] = Long.parseLong(st.nextToken());
            }
            Arrays.sort(a);

            long[] gaps = new long[m];
            for (int i = 0; i < m - 1; i++) {
                gaps[i] = a[i + 1] - a[i] - 1;
            }
            gaps[m - 1] = (n - a[m - 1]) + (a[0] - 1);

            Arrays.sort(gaps);
            long saved = 0;
            long daysElapsed = 0;

            for (int i = m - 1; i >= 0; i--) {
                long rem = gaps[i] - 2 * daysElapsed;
                if (rem <= 0) {
                    break;
                }
                if (rem == 1) {
                    saved += 1;
                    daysElapsed += 1;
                } 
                else {
                    saved += rem - 1;
                    daysElapsed += 2;
                }
            }

            out.append(n - saved).append('\n');
        }

        System.out.print(out);
    }
}
