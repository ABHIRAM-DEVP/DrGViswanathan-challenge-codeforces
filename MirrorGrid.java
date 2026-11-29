import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class MirrorGrid{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;

        int t = Integer.parseInt(line.trim());
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            char[][] grid = new char[n][n];

            for (int i = 0; i < n; i++) {
                grid[i] = br.readLine().trim().toCharArray();
            }

            int totalFlips = 0;
            for (int r = 0; r < n / 2; r++) {
                for (int c = 0; c < (n + 1) / 2; c++) {
                    int ones = 0;
                    ones += grid[r][c] - '0';
                    ones += grid[c][n - 1 - r] - '0';
                    ones += grid[n - 1 - r][n - 1 - c] - '0';
                    ones += grid[n - 1 - c][r] - '0';

                    totalFlips += Math.min(ones, 4 - ones);
                }
            }

            out.append(totalFlips).append('\n');
        }

        System.out.print(out);
    }
}
