import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.StringTokenizer;

public class DolceVita{
    public static void main(String[] args) throws IOException {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer tokenizer = null;

        String firstLine = reader.readLine();
        if (firstLine == null) {
            return;
        }
        int testCases = Integer.parseInt(firstLine.trim());
        StringBuilder output = new StringBuilder();

        for (int tc = 0; tc < testCases; tc++) {
            while (tokenizer == null || !tokenizer.hasMoreTokens()) {
                String line = reader.readLine();
                if (line == null) {
                    return;
                }
                tokenizer = new StringTokenizer(line);
            }
            int shopCount = Integer.parseInt(tokenizer.nextToken());
            long dailyBudget = Long.parseLong(tokenizer.nextToken());

            long[] prices = new long[shopCount];
            for (int i = 0; i < shopCount; i++) {
                while (tokenizer == null || !tokenizer.hasMoreTokens()) {
                    String line = reader.readLine();
                    if (line == null) {
                        return;
                    }
                    tokenizer = new StringTokenizer(line);
                }
                prices[i] = Long.parseLong(tokenizer.nextToken());
            }

            Arrays.sort(prices);

            long prefixSum = 0L;
            long totalPacks = 0L;

            for (int i = 0; i < shopCount; i++) {
                prefixSum += prices[i];
                if (prefixSum <= dailyBudget) {
                    long prefixSize = i + 1L;
                    long remainingBudget = dailyBudget - prefixSum;
                    totalPacks += (remainingBudget / prefixSize) + 1L;
                } else {
                    break;
                }
            }

            output.append(totalPacks).append('\n');
        }

        System.out.print(output);
    }
}
