import java.util.*;

public class SolutionTest {
    static char[][] parse(String[] rows) {
        char[][] b = new char[9][];
        for (int i = 0; i < 9; i++) b[i] = rows[i].toCharArray();
        return b;
    }

    static void validFull(char[][] b, char[][] puzzle) {
        for (int i = 0; i < 9; i++) {
            for (int j = 0; j < 9; j++) {
                if (b[i][j] < '1' || b[i][j] > '9') throw new AssertionError("cell " + i + "," + j + " not filled");
                if (puzzle[i][j] != '.' && puzzle[i][j] != b[i][j]) throw new AssertionError("given clue changed at " + i + "," + j);
            }
        }
        for (int k = 0; k < 9; k++) {
            boolean[] r = new boolean[10], c = new boolean[10], x = new boolean[10];
            for (int t = 0; t < 9; t++) {
                int a = b[k][t] - '0', d = b[t][k] - '0', e = b[k / 3 * 3 + t / 3][k % 3 * 3 + t % 3] - '0';
                if (r[a] || c[d] || x[e]) throw new AssertionError("duplicate digit in unit " + k + "\n" + Arrays.deepToString(b));
                r[a] = c[d] = x[e] = true;
            }
        }
    }

    static void check(String[] puzzle, String[] exp) {
        char[][] p = parse(puzzle);
        char[][] b = parse(puzzle);
        new Solution().solveSudoku(b);
        validFull(b, p);
        if (exp != null && !Arrays.deepEquals(b, parse(exp)))
            throw new AssertionError("expected " + Arrays.toString(exp) + " got " + Arrays.deepToString(b));
    }

    public static void main(String[] args) {
        String[] ex = {"53..7....", "6..195...", ".98....6.", "8...6...3", "4..8.3..1", "7...2...6", ".6....28.", "...419..5", "....8..79"};
        String[] sol = {"534678912", "672195348", "198342567", "859761423", "426853791", "713924856", "961537284", "287419635", "345286179"};
        check(ex, sol);
        // already solved board stays the same
        check(sol, sol);
        // one empty cell
        String[] one = sol.clone();
        one[0] = ".34678912";
        check(one, sol);
        // hard puzzle with few clues (17-clue style, unique solution)
        String[] hard = {"8........", "..36.....", ".7..9.2..", ".5...7...", "....457..", "...1...3.", "..1....68", "..85...1.", ".9....4.."};
        String[] hardSol = {"812753649", "943682175", "675491283", "154237896", "369845721", "287169534", "521974368", "438526917", "796318452"};
        check(hard, hardSol);
        // random: blank cells from the solved example, any valid fill must keep clues
        Random rnd = new Random(5);
        for (int t = 0; t < 200; t++) {
            String[] p = sol.clone();
            for (int k = 0; k < 30; k++) {
                int i = rnd.nextInt(9), j = rnd.nextInt(9);
                char[] row = p[i].toCharArray();
                row[j] = '.';
                p[i] = new String(row);
            }
            check(p, null);
        }
        System.out.println("All tests passed");
    }
}
