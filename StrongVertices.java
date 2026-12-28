import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class StrongVertices{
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

            long[] a = new long[n];
            for (int i = 0; i < n; i++) {
                while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                a[i] = Long.parseLong(st.nextToken());
            }

            long[] diff = new long[n];
            long maxDiff = Long.MIN_VALUE;
            for (int i = 0; i < n; i++) {
                while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                long b = Long.parseLong(st.nextToken());
                diff[i] = a[i] - b;
                if (diff[i] > maxDiff) {
                    maxDiff = diff[i];
                }
            }

            int count = 0;
            StringBuilder indices = new StringBuilder();
            for (int i = 0; i < n; i++) {
                if (diff[i] == maxDiff) {
                    count++;
                    if (count > 1) indices.append(' ');
                    indices.append(i + 1);
                }
            }

            out.append(count).append('\n').append(indices).append('\n');
        }

        System.out.print(out);
    }
}
