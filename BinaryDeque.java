import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class BinaryDeque {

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
            int arrayLength = Integer.parseInt(tokenizer.nextToken());

            while (tokenizer == null || !tokenizer.hasMoreTokens()) {
                String line = reader.readLine();
                if (line == null) {
                    return;
                }
                tokenizer = new StringTokenizer(line);
            }
            int targetSum = Integer.parseInt(tokenizer.nextToken());

            int[] elements = new int[arrayLength];
            int totalSum = 0;
            for (int index = 0; index < arrayLength; index++) {
                while (tokenizer == null || !tokenizer.hasMoreTokens()) {
                    String line = reader.readLine();
                    if (line == null) {
                        return;
                    }
                    tokenizer = new StringTokenizer(line);
                }
                elements[index] = Integer.parseInt(tokenizer.nextToken());
                totalSum += elements[index];
            }

            if (totalSum < targetSum) {
                output.append(-1).append('\n');
                continue;
            }

            int leftPointer = 0;
            int currentSum = 0;
            int maxWindowLength = -1;

            for (int rightPointer = 0; rightPointer < arrayLength; rightPointer++) {
                currentSum += elements[rightPointer];

                while (leftPointer <= rightPointer && currentSum > targetSum) {
                    currentSum -= elements[leftPointer];
                    leftPointer++;
                }

                if (currentSum == targetSum) {
                    int windowLength = rightPointer - leftPointer + 1;
                    if (windowLength > maxWindowLength) {
                        maxWindowLength = windowLength;
                    }
                }
            }

            if (maxWindowLength == -1) {
                output.append(-1).append('\n');
            } else {
                output.append(arrayLength - maxWindowLength).append('\n');
            }
        }

        System.out.print(output.toString());
    }
}
