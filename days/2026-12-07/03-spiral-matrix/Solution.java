import java.util.*;

class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> res = new ArrayList<>();
        int top = 0, bot = matrix.length - 1, l = 0, r = matrix[0].length - 1;
        while (top <= bot && l <= r) {
            for (int j = l; j <= r; j++) res.add(matrix[top][j]);
            top++;
            for (int i = top; i <= bot; i++) res.add(matrix[i][r]);
            r--;
            if (top <= bot) {
                for (int j = r; j >= l; j--) res.add(matrix[bot][j]);
                bot--;
            }
            if (l <= r) {
                for (int i = bot; i >= top; i--) res.add(matrix[i][l]);
                l++;
            }
        }
        return res;
    }
}
