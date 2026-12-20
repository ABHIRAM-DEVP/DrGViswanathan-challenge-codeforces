import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class DistrictsConnection{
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
            int[] a = new int[n + 1];
            
            for(int i=1; i <= n; i++){
                while (st == null || !st.hasMoreTokens()) st = new StringTokenizer(br.readLine());
                a[i] = Integer.parseInt(st.nextToken());
            }

            int anchor = -1;
            List<int[]> edges = new ArrayList<>(n - 1);

            for (int i = 2; i <= n; i++) {
                if (a[i] != a[1]) {
                    edges.add(new int[]{1, i});
                    anchor = i;
                }
            }

            if (anchor == -1) {
                out.append("NO\n");
                continue;
            }

            for(int i = 2; i <= n; i++){
                if (a[i] == a[1]) {
                    edges.add(new int[]{anchor, i});
                }
            }

            out.append("YES\n");
            for(int[] e : edges){
                out.append(e[0]).append(' ').append(e[1]).append('\n');
            }
        }
        System.out.print(out);
    }
}
