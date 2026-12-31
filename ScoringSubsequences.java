import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.StringTokenizer;

public class ScoringSubsequences{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int t = Integer.parseInt(st.nextToken());

        StringBuilder out = new StringBuilder();
        while (t-- > 0) {
            int n = Integer.parseInt(nextToken(br));
            int[] a = new int[n];
            for (int i = 0; i < n; i++) {
                a[i] = Integer.parseInt(nextToken(br));
            }

            Deque<Integer> window = new ArrayDeque<>();
            for (int i = 0; i < n; i++) {
                window.addLast(a[i]);
                while (!window.isEmpty() && window.peekFirst() < window.size()) {
                    window.pollFirst();
                }
                out.append(window.size());
                if (i + 1 < n) out.append(' ');
            }
            out.append('\n');
        }

        System.out.print(out);
    }

    private static StringTokenizer currentTokenizer = null;

    private static String nextToken(BufferedReader br) throws IOException {
        while (currentTokenizer == null || !currentTokenizer.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) return null;
            currentTokenizer = new StringTokenizer(line);
        }
        return currentTokenizer.nextToken();
    }
}
