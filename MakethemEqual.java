import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class MakethemEqual{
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
            char c = st.nextToken().charAt(0);

            while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            String s = st.nextToken();

            boolean allEqual = true;
            for (int i = 0; i < n; i++) {
                if (s.charAt(i) != c) {
                    allEqual = false;
                    break;
                }
            }

            if (allEqual) {
                out.append("0\n");
                continue;
            }

            int singleX = -1;
            for (int x = 1; x <= n; x++) {
                boolean ok = true;
                for (int mult = x; mult <= n; mult += x) {
                    if (s.charAt(mult - 1) != c) {
                        ok = false;
                        break;
                    }
                }
                if (ok) {
                    singleX = x;
                    break;
                }
            }

            if (singleX != -1) {
                out.append("1\n").append(singleX).append('\n');
            } else {
                out.append("2\n").append(n - 1).append(' ').append(n).append('\n');
            }
        }

        System.out.print(out);
    }
}
