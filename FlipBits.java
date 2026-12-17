import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class FlipBits{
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
            int n = Integer.parseInt(nextToken(br, st));
            st = null;
            String a = nextToken(br, st);
            st = null;
            String b = nextToken(br, st);
            st = null;

            out.append(canTransform(a, b, n) ? "YES\n" : "NO\n");
        }
        System.out.print(out);
    }

    private static boolean canTransform(String a, String b, int n) {
        boolean[] canFlip = new boolean[n];
        int balance = 0;
        for (int i = 0; i < n; i++) {
            balance += (a.charAt(i) == '1') ? 1 : -1;
            if (balance == 0) {
                canFlip[i] = true;
            }
        }

        boolean flipped = false;
        for (int i = n - 1; i >= 0; i--) {
            int cur = (a.charAt(i) - '0') ^ (flipped ? 1 : 0);
            int want = b.charAt(i) - '0';
            if (cur != want) {
                if (!canFlip[i]) {
                    return false;
                }
                flipped = !flipped;
            }
        }
        return true;
    }

    private static String nextToken(BufferedReader br, StringTokenizer st) throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            String s = br.readLine();
            if (s == null) {
                return "";
            }
            String trimmed = s.trim();
            if (!trimmed.isEmpty()) {
                return trimmed;
            }
        }
        return st.nextToken();
    }
}
