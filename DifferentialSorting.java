import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class DifferentialSorting{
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

            boolean sorted = true;
            for (int i = 1; i < n; i++) {
                if (a[i] < a[i - 1]) {
                    sorted = false;
                    break;
                }
            }

            if (sorted) {
                out.append("0\n");
            } else if (a[n - 2] > a[n - 1] || a[n - 1] > a[n] || a[n] < 0) {
                out.append("-1\n");
            } else {
                out.append(n - 2).append('\n');
                for (int i = 1; i <= n - 2; i++) {
                    out.append(i).append(' ').append(n - 1).append(' ').append(n).append('\n');
                }
            }
        }

        System.out.print(out);
    }
}
