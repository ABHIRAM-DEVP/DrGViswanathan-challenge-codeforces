import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.StringTokenizer;

public class StableGroups{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = nextTokenLine(br, null);
        if (st == null) {
            return;
        }

        int n = Integer.parseInt(st.nextToken());
        long k = Long.parseLong(st.nextToken());
        long x = Long.parseLong(st.nextToken());

        long[] a = new long[n];
        int idx = 0;
        while (idx < n) {
            st = nextTokenLine(br, st);
            while (st != null && st.hasMoreTokens() && idx < n) {
                a[idx++] = Long.parseLong(st.nextToken());
            }
        }

        Arrays.sort(a);

        List<Long> neededStudents = new ArrayList<>();
        long groups = 1;

        for (int i = 0; i + 1 < n; i++) {
            long diff = a[i + 1] - a[i];
            if (diff > x) {
                groups++;
                neededStudents.add((diff - 1) / x);
            }
        }

        Collections.sort(neededStudents);

        for (long need : neededStudents) {
            if (k >= need) {
                k -= need;
                groups--;
            } else {
                break;
            }
        }

        System.out.println(groups);
    }

    private static StringTokenizer nextTokenLine(BufferedReader br, StringTokenizer current) throws IOException {
        while (current == null || !current.hasMoreTokens()) {
            String line = br.readLine();
            if (line == null) {
                return null;
            }
            current = new StringTokenizer(line);
        }
        return current;
    }
}
