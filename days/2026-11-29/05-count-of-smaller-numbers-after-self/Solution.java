import java.util.*;

class Solution {
    int[] bit = new int[20002];

    void add(int i) {
        for (; i < bit.length; i += i & -i) bit[i]++;
    }

    int query(int i) {
        int sum = 0;
        for (; i > 0; i -= i & -i) sum += bit[i];
        return sum;
    }

    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        Integer[] res = new Integer[n];
        for (int i = n - 1; i >= 0; i--) {
            int v = nums[i] + 10001;
            res[i] = query(v - 1);
            add(v);
        }
        return Arrays.asList(res);
    }
}
