import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class MakeitAlternating{
    static final long MOD = 998244353L;

    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;

        int t = Integer.parseInt(line.trim());
        StringBuilder out = new StringBuilder();

        // Precompute factorials up to max possible n (200,000 in Codeforces 1879C)
        int maxN = 200005;
        long[] fact = new long[maxN];
        fact[0] = 1;
        for (int i = 1; i < maxN; i++) {
            fact[i] = (fact[i - 1] * i) % MOD;
        }

        while (t-- > 0) {
            String s = br.readLine();
            while (s != null && s.isEmpty()) {
                s = br.readLine();
            }
            if (s == null) break;

            int n = s.length();
            int blocks = 0;
            long ways = 1;

            int i = 0;
            while (i < n) {
                int j = i;
                while (j < n && s.charAt(j) == s.charAt(i)) {
                    j++;
                }
                int len = j - i;
                blocks++;
                ways = (ways * len) % MOD;
                i = j;
            }

            int minOps = n - blocks;
            ways = (ways * fact[minOps]) % MOD;

            out.append(minOps).append(' ').append(ways).append('\n');
        }

        System.out.print(out);
    }
}
