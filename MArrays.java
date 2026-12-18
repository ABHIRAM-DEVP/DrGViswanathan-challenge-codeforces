import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class MArrays{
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
            int m = Integer.parseInt(st.nextToken());

            int[] cnt = new int[m];
            for (int i = 0; i < n; i++) {
                while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                int x = Integer.parseInt(st.nextToken());
                cnt[x % m]++;
            }

            long ans = 0;
            if (cnt[0] > 0) {
                ans++;
            }

            for (int r = 1; r * 2 < m; r++) {
                int a = cnt[r];
                int b = cnt[m - r];
                if (a == 0 && b == 0) continue;
                int diff = Math.abs(a - b);
                ans += 1L + Math.max(0, diff - 1);
            }

            if (m % 2 == 0 && cnt[m / 2] > 0) {
                ans++;
            }

            out.append(ans).append('\n');
        }

        System.out.print(out);
    }
}
