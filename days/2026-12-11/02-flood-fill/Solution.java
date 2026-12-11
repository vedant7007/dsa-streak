class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int old = image[sr][sc];
        if (old != color) dfs(image, sr, sc, old, color);
        return image;
    }

    void dfs(int[][] g, int i, int j, int old, int c) {
        if (i < 0 || j < 0 || i >= g.length || j >= g[0].length || g[i][j] != old) return;
        g[i][j] = c;
        dfs(g, i + 1, j, old, c);
        dfs(g, i - 1, j, old, c);
        dfs(g, i, j + 1, old, c);
        dfs(g, i, j - 1, old, c);
    }
}
