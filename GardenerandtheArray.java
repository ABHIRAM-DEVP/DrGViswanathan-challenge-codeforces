import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.StringTokenizer;

public class GardenerandtheArray{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());
        int t = Integer.parseInt(st.nextToken());

        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = Integer.parseInt(nextToken(br, refSt -> st = refSt, st));
            int[][] bits = new int[n][];
            HashMap<Integer, Integer> freq = new HashMap<>(n * 2);

            for (int i = 0; i < n; i++) {
                int k = Integer.parseInt(nextToken(br, refSt -> st = refSt, st));
                bits[i] = new int[k];
                for (int j = 0; j < k; j++) {
                    int p = Integer.parseInt(nextToken(br, refSt -> st = refSt, st));
                    bits[i][j] = p;
                    freq.put(p, freq.getOrDefault(p, 0) + 1);
                }
            }

            boolean possible = false;
            for (int i = 0; i < n; i++) {
                boolean allShared = true;
                for (int p : bits[i]) {
                    if (freq.get(p) == 1) {
                        allShared = false;
                        break;
                    }
                }
                if (allShared) {
                    possible = true;
                    break;
                }
            }

            out.append(possible ? "Yes\n" : "No\n");
        }

        System.out.print(out);
    }

    private interface TokenizerSetter {
        void set(StringTokenizer st);
    }

    private static String nextToken(BufferedReader br, TokenizerSetter setter, StringTokenizer st) throws IOException {
        while (st == null || !st.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) return null;
            st = new StringTokenizer(line);
            setter.set(st);
        }
        return st.nextToken();
    }
}
