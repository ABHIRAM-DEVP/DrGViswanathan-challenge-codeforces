import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashSet;
import java.util.StringTokenizer;
import java.util.concurrent.ThreadLocalRandom;

public class RomanticGlasses{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder out = new StringBuilder();
        
        String line = br.readLine();
        if (line == null) return;
        int t = Integer.parseInt(line.trim());
        
        // Random salt to prevent worst-case HashSet collisions on Codeforces
        final long salt = ThreadLocalRandom.current().nextLong();

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            StringTokenizer st = new StringTokenizer(br.readLine());
            
            HashSet<Long> seen = new HashSet<>(n * 2);
            seen.add(0L ^ salt);
            
            long prefixSum = 0;
            boolean found = false;
            
            for (int i = 1; i <= n; i++) {
                long val = Long.parseLong(st.nextToken());
                if (i % 2 == 0) {
                    val = -val;
                }
                prefixSum += val;
                
                if (!seen.add(prefixSum ^ salt)) {
                    found = true;
                }
            }
            
            out.append(found ? "YES\n" : "NO\n");
        }
        
        System.out.print(out);
    }
}
