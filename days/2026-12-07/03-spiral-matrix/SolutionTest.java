import java.util.*;

public class SolutionTest {
    static void check(int[][] m, List<Integer> exp) {
        List<Integer> got = new Solution().spiralOrder(m);
        if (!got.equals(exp)) throw new AssertionError("spiralOrder(" + Arrays.deepToString(m) + ") expected " + exp + " got " + got);
    }

    // brute force: walk with direction vectors and a visited grid
    static List<Integer> brute(int[][] m) {
        int R = m.length, C = m[0].length;
        boolean[][] vis = new boolean[R][C];
        int[] dr = {0, 1, 0, -1}, dc = {1, 0, -1, 0};
        List<Integer> out = new ArrayList<>();
        int r = 0, c = 0, d = 0;
        for (int k = 0; k < R * C; k++) {
            out.add(m[r][c]);
            vis[r][c] = true;
            int nr = r + dr[d], nc = c + dc[d];
            if (nr < 0 || nr >= R || nc < 0 || nc >= C || vis[nr][nc]) {
                d = (d + 1) % 4;
                nr = r + dr[d]; nc = c + dc[d];
            }
            r = nr; c = nc;
        }
        return out;
    }

    public static void main(String[] args) {
        check(new int[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}}, Arrays.asList(1, 2, 3, 6, 9, 8, 7, 4, 5));
        check(new int[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}}, Arrays.asList(1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7));
        check(new int[][]{{7}}, Arrays.asList(7));
        check(new int[][]{{1, 2, 3}}, Arrays.asList(1, 2, 3));
        check(new int[][]{{1}, {2}, {3}}, Arrays.asList(1, 2, 3));
        check(new int[][]{{-1, -2}, {-3, -4}}, Arrays.asList(-1, -2, -4, -3));
        Random rnd = new Random(3);
        for (int t = 0; t < 200; t++) {
            int R = 1 + rnd.nextInt(10), C = 1 + rnd.nextInt(10);
            int[][] m = new int[R][C];
            for (int i = 0; i < R; i++) for (int j = 0; j < C; j++) m[i][j] = rnd.nextInt(201) - 100;
            check(m, brute(m));
        }
        System.out.println("All tests passed");
    }
}
