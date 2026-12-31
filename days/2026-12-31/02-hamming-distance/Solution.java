class Solution {
    public int hammingDistance(int x, int y) {
        int z = x ^ y, cnt = 0;
        while (z != 0) {
            z &= z - 1;
            cnt++;
        }
        return cnt;
    }
}
