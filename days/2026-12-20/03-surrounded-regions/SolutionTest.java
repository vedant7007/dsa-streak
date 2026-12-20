import java.util.*;

public class SolutionTest {
    static char[][] g(String... rows) {
        char[][] b = new char[rows.length][];
        for (int i = 0; i < rows.length; i++) b[i] = rows[i].toCharArray();
        return b;
    }
    static String str(char[][] b) {
        StringBuilder sb = new StringBuilder();
        for (char[] r : b) sb.append(new String(r)).append('/');
        return sb.toString();
    }
    static char[][] brute(char[][] in) {
        int m = in.length, n = in[0].length;
        char[][] b = new char[m][];
        for (int i = 0; i < m; i++) b[i] = in[i].clone();
        boolean[][] seen = new boolean[m][n];
        int[] dx = {1, -1, 0, 0}, dy = {0, 0, 1, -1};
        for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) {
            if (in[i][j] != 'O' || seen[i][j]) continue;
            List<int[]> comp = new ArrayList<>();
            ArrayDeque<int[]> q = new ArrayDeque<>();
            q.add(new int[]{i, j}); seen[i][j] = true;
            boolean edge = false;
            while (!q.isEmpty()) {
                int[] c = q.poll(); comp.add(c);
                if (c[0] == 0 || c[1] == 0 || c[0] == m - 1 || c[1] == n - 1) edge = true;
                for (int d = 0; d < 4; d++) {
                    int x = c[0] + dx[d], y = c[1] + dy[d];
                    if (x >= 0 && y >= 0 && x < m && y < n && in[x][y] == 'O' && !seen[x][y]) { seen[x][y] = true; q.add(new int[]{x, y}); }
                }
            }
            if (!edge) for (int[] c : comp) b[c[0]][c[1]] = 'X';
        }
        return b;
    }
    static void check(char[][] b, char[][] exp) {
        String in = str(b);
        new Solution().solve(b);
        if (!str(b).equals(str(exp))) throw new AssertionError(in + " expected " + str(exp) + " got " + str(b));
    }
    public static void main(String[] args) {
        check(g("XXXX", "XOOX", "XXOX", "XOXX"), g("XXXX", "XXXX", "XXXX", "XOXX"));
        check(g("X"), g("X"));
        check(g("O"), g("O"));
        check(g("OOO", "OOO", "OOO"), g("OOO", "OOO", "OOO"));
        check(g("XXX", "XOX", "XXX"), g("XXX", "XXX", "XXX"));
        check(g("XOX", "XOX", "XXX"), g("XOX", "XOX", "XXX"));
        char[][] big = new char[200][200];
        for (char[] r : big) Arrays.fill(r, 'O');
        check(big, brute(big));
        char[][] snake = new char[200][200];
        for (int i = 0; i < 200; i++) for (int j = 0; j < 200; j++) snake[i][j] = (i == 0 || i == 199 || j == 0 || j == 199) ? 'X' : 'O';
        check(snake, brute(snake));
        Random r = new Random(11);
        for (int t = 0; t < 200; t++) {
            int m = 1 + r.nextInt(6), n = 1 + r.nextInt(6);
            char[][] b = new char[m][n];
            for (int i = 0; i < m; i++) for (int j = 0; j < n; j++) b[i][j] = r.nextBoolean() ? 'O' : 'X';
            check(b, brute(b));
        }
        System.out.println("all tests passed");
    }
}
