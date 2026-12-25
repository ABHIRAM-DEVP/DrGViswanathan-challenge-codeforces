import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

public class DivideAndEqualize{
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

            Map<Integer, Integer> primeCount = new HashMap<>();

            for (int i = 0; i < n; i++) {
                while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                int x = Integer.parseInt(st.nextToken());

                for (int d = 2; (long) d * d <= x; d++) {
                    while (x % d == 0) {
                        primeCount.merge(d, 1, Integer::sum);
                        x /= d;
                    }
                }
                if (x > 1) {
                    primeCount.merge(x, 1, Integer::sum);
                }
            }

            boolean possible = true;
            for (int count : primeCount.values()) {
                if (count % n != 0) {
                    possible = false;
                    break;
                }
            }

            out.append(possible ? "YES\n" : "NO\n");
        }

        System.out.print(out);
    }
}
