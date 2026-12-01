import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class StoneAgeProblem{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;

        StringTokenizer st = new StringTokenizer(line);
        int n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());

        long[] a = new long[n + 1];
        int[] lastUpdatedVersion = new int[n + 1];
        long totalSum = 0;

        for (int i = 1; i <= n; i++) {
            while (st == null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            a[i] = Long.parseLong(st.nextToken());
            totalSum += a[i];
        }

        int globalVersion = 0;
        long globalVal = 0;
        StringBuilder out = new StringBuilder();

        for (int query = 0; query < q; query++) {
            while (st == null || !st.hasMoreTokens()) {
                st = new StringTokenizer(br.readLine());
            }
            int type = Integer.parseInt(st.nextToken());

            if (type == 1) {
                while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                int idx = Integer.parseInt(st.nextToken());

                while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                long x = Long.parseLong(st.nextToken());

                long currentVal = (lastUpdatedVersion[idx] < globalVersion) ? globalVal : a[idx];
                totalSum += (x - currentVal);
                a[idx] = x;
                lastUpdatedVersion[idx] = globalVersion;
            } else {
                while (!st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                long x = Long.parseLong(st.nextToken());

                globalVersion++;
                globalVal = x;
                totalSum = (long) n * x;
            }

            out.append(totalSum).append('\n');
        }

        System.out.print(out);
    }
}
