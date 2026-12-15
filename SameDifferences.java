import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class SameDifferences{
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

            Map<Long, Long> freq = new HashMap<>();
            long ans = 0;

            for (int i = 1; i <= n; i++) {
                while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                long a = Long.parseLong(st.nextToken());
                long diff = a - i;

                long seen = freq.getOrDefault(diff, 0L);
                ans += seen;
                freq.put(diff, seen + 1L);
            }

            out.append(ans).append('\n');
        }

        System.out.print(out);
    }
}
