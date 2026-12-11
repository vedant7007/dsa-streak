import java.util.*;

public class SolutionTest {
    static int[][] copy(int[][] a) {
        int[][] b = new int[a.length][];
        for (int i = 0; i < a.length; i++) b[i] = a[i].clone();
        return b;
    }
    static int[][] brute(int[][] img, int sr, int sc, int color) {
        int[][] g = copy(img);
        int old = g[sr][sc];
        boolean[][] vis = new boolean[g.length][g[0].length];
        ArrayDeque<int[]> q = new ArrayDeque<>();
        q.add(new int[]{sr, sc});
        vis[sr][sc] = true;
        int[] d = {1, 0, -1, 0, 1};
        while (!q.isEmpty()) {
            int[] c = q.poll();
            g[c[0]][c[1]] = color;
            for (int k = 0; k < 4; k++) {
                int x = c[0] + d[k], y = c[1] + d[k + 1];
                if (x >= 0 && y >= 0 && x < g.length && y < g[0].length && !vis[x][y] && img[x][y] == old) {
                    vis[x][y] = true;
                    q.add(new int[]{x, y});
                }
            }
        }
        return g;
    }
    static void check(int[][] img, int sr, int sc, int color, int[][] exp) {
        int[][] got = new Solution().floodFill(copy(img), sr, sc, color);
        if (!Arrays.deepEquals(got, exp))
            throw new AssertionError("image=" + Arrays.deepToString(img) + " expected " + Arrays.deepToString(exp) + " got " + Arrays.deepToString(got));
    }
    public static void main(String[] args) {
        check(new int[][]{{1,1,1},{1,1,0},{1,0,1}}, 1, 1, 2, new int[][]{{2,2,2},{2,2,0},{2,0,1}});
        check(new int[][]{{0,0,0},{0,0,0}}, 0, 0, 0, new int[][]{{0,0,0},{0,0,0}});
        check(new int[][]{{5}}, 0, 0, 9, new int[][]{{9}});
        check(new int[][]{{1,2},{2,1}}, 0, 0, 3, new int[][]{{3,2},{2,1}});
        check(new int[][]{{0,0},{0,0}}, 1, 1, 65535, new int[][]{{65535,65535},{65535,65535}});
        int[][] big = new int[50][50];
        int[][] bigExp = new int[50][50];
        for (int[] row : bigExp) Arrays.fill(row, 7);
        check(big, 25, 25, 7, bigExp);
        Random r = new Random(3);
        for (int k = 0; k < 300; k++) {
            int m = 1 + r.nextInt(6), n = 1 + r.nextInt(6);
            int[][] g = new int[m][n];
            for (int[] row : g) for (int j = 0; j < n; j++) row[j] = r.nextInt(3);
            int sr = r.nextInt(m), sc = r.nextInt(n), c = r.nextInt(3);
            check(g, sr, sc, c, brute(g, sr, sc, c));
        }
        System.out.println("all tests passed");
    }
}
