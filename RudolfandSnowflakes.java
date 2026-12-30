import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class RudolfandSnowflakes{
    static final int MAX_N = 1_000_000;

    public static void main(String[] args) throws IOException {
        boolean[] possible = new boolean[MAX_N + 1];

        for (long k = 2; k * k + k + 1 <= MAX_N; k++) {
            long term = k * k;
            long sum = 1 + k + term;
            while (sum <= MAX_N) {
                possible[(int) sum] = true;
                if (term > MAX_N / k) break;
                term *= k;
                sum += term;
            }
        }

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;

        int t = Integer.parseInt(line.trim());
        StringBuilder out = new StringBuilder();
        StringTokenizer st = null;

        while (t-- > 0) {
            while (st == null || !st.hasMoreTokens()) {
                line = br.readLine();
                if (line == null) break;
                st = new StringTokenizer(line);
            }
            if (st == null || !st.hasMoreTokens()) break;

            int n = Integer.parseInt(st.nextToken());
            out.append((n <= MAX_N && possible[n]) ? "YES\n" : "NO\n");
        }

        System.out.print(out);
    }
}
