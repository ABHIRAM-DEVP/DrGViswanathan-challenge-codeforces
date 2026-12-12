import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Set;

public class PrinzessinderVerurteilung{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            String s = br.readLine().trim();

            Set<String> substrings = new HashSet<>();
            for (int len = 1; len <= 3; len++) {
                for (int i = 0; i <= n - len; i++) {
                    substrings.add(s.substring(i, i + len));
                }
            }

            Queue<String> queue = new LinkedList<>();
            for (char c = 'a'; c <= 'z'; c++) {
                queue.offer(String.valueOf(c));
            }

            while (!queue.isEmpty()) {
                String curr = queue.poll();
                if (!substrings.contains(curr)) {
                    out.append(curr).append('\n');
                    break;
                }
                for (char c = 'a'; c <= 'z'; c++) {
                    queue.offer(curr + c);
                }
            }
        }
        System.out.print(out);
    }
}
