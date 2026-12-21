import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class RockAndLever{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            // Array to count frequencies of each MSB position (0 to 30 for a_i <= 10^9)
            long[] msbCount = new long[32];

            st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                int x = Integer.parseInt(st.nextToken());
                // Find the position of the highest set bit
                int msb = 31 - Integer.numberOfLeadingZeros(x);
                msbCount[msb]++;
            }

            long ans = 0;
            for (long count : msbCount) {
                ans += count * (count - 1) / 2;
            }

            out.append(ans).append('\n');
        }

        System.out.print(out.toString());
    }
}
