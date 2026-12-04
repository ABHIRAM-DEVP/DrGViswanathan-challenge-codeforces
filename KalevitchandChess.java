import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class KalevitchandChess{
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        char[][] grid = new char[8][8];

        for (int r = 0; r < 8; r++) {
            String line = br.readLine();
            while (line != null && line.trim().isEmpty()) {
                line = br.readLine();
            }
            if (line == null) return;
            grid[r] = line.trim().toCharArray();
        }

        int fullRows = 0;
        for(int r = 0; r < 8; r++){
            boolean allBlack = true;
            for (int c = 0; c < 8; c++){
                if (grid[r][c] != 'B'){
                    allBlack = false;
                    break;
                }
            }
            if (allBlack) fullRows++;
        }

        int fullCols = 0;
        for (int c = 0; c < 8; c++) {
            boolean allBlack = true;
            for (int r = 0; r < 8; r++) {
                if (grid[r][c] != 'B') {
                    allBlack = false;
                    break;
                }
            }
            if (allBlack) fullCols++;
        }
        int ans = (fullRows == 8 && fullCols == 8) ? 8 : (fullRows + fullCols);
        System.out.println(ans);
    }
}
