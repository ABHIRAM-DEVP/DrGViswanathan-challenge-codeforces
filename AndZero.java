import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class AndZero{
    private static final long MOD = 1_000_000_007L;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = null;

        String line = br.readLine();
        if (line == null) {
            return;
        }
        int t = Integer.parseInt(line.trim());

        StringBuilder out = new StringBuilder();
        for (int tc = 0; tc < t; tc++) {
            while (st == null || !st.hasMoreTokens()) {
                String nextLine = br.readLine();
                if (nextLine == null) {
                    return;
                }
                st = new StringTokenizer(nextLine);
            }
            long n = Long.parseLong(st.nextToken());
            int k = Integer.parseInt(st.nextToken());

            out.append(modPow(n % MOD, k, MOD)).append('\n');
        }
        System.out.print(out);
    }

    private static long modPow(long base, long exp, long mod) {
        long res = 1L;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1L) == 1L) {
                res = (res * base) % mod;
            }
            base = (base * base) % mod;
            exp >>= 1;
        }
        return res;
    }
}
