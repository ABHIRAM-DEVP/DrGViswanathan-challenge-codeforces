import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class GrandmaCapaKnitsaScarf{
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

            while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
            String s = st.nextToken();

            int ans = Integer.MAX_VALUE;

            for (char ch = 'a'; ch <= 'z'; ch++) {
                int l = 0, r = n - 1;
                int deletions = 0;
                boolean possible = true;

                while (l < r) {
                    if (s.charAt(l) == s.charAt(r)) {
                        l++;
                        r--;
                    } 
                    else if (s.charAt(l) == ch) {
                        deletions++;
                        l++;
                    } 
                    else if (s.charAt(r) == ch) {
                        deletions++;
                        r--;
                    } 
                    else {
                        possible = false;
                        break;
                    }
                }

                if (possible) {
                    ans = Math.min(ans, deletions);
                }
            }

            out.append(ans == Integer.MAX_VALUE ? -1 : ans).append('\n');
        }

        System.out.print(out);
    }
}
