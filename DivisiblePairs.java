import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class DivisiblePairs{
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
            long x = Long.parseLong(st.nextToken());
            long y = Long.parseLong(st.nextToken());
            Map<Long, Long> freq = new HashMap<>(n * 2);
            long ans = 0;

            for (int i = 0; i < n; i++) {
                while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                long a = Long.parseLong(st.nextToken());
                long rx = a % x;
                long ry = a % y;
                long needX = (x - rx) % x;
                long needKey = (needX << 32) | (ry & 0xffffffffL);
                ans += freq.getOrDefault(needKey, 0L);
                long curKey = (rx << 32) | (ry & 0xffffffffL);
                freq.put(curKey, freq.getOrDefault(curKey, 0L) + 1L);
            }
            out.append(ans).append('\n');
        }
        System.out.print(out);
    }
}
