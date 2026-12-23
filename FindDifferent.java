import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class FindDifferent{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        
        int t = Integer.parseInt(br.readLine().trim());
        while (t-- > 0) {
            int n = Integer.parseInt(br.readLine().trim());
            int[] a = new int[n];
            
            StringTokenizer st = new StringTokenizer(br.readLine());
            for (int i = 0; i < n; i++) {
                a[i] = Integer.parseInt(st.nextToken());
            }
            
            int[] prevDiff = new int[n];
            prevDiff[0] = -1;
            for (int i = 1; i < n; i++) {
                if (a[i] != a[i - 1]) {
                    prevDiff[i] = i - 1;
                } else {
                    prevDiff[i] = prevDiff[i - 1];
                }
            }
            
            int q = Integer.parseInt(br.readLine().trim());
            for (int i = 0; i < q; i++) {
                st = new StringTokenizer(br.readLine());
                int l = Integer.parseInt(st.nextToken()) - 1;
                int r = Integer.parseInt(st.nextToken()) - 1;
                
                if (prevDiff[r] >= l) {
                    sb.append(prevDiff[r] + 1).append(' ').append(r + 1).append('\n');
                } else {
                    sb.append("-1 -1\n");
                }
            }
            sb.append('\n');
        }
        
        System.out.print(sb);
    }
}
