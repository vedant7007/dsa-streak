import java.util.*;

class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) map.put(nums[i], i);
        for (int[] op : operations) {
            int i = map.remove(op[0]);
            nums[i] = op[1];
            map.put(op[1], i);
        }
        return nums;
    }
}
