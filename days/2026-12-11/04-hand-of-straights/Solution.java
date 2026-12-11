import java.util.*;

class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        if (hand.length % groupSize != 0) return false;
        TreeMap<Integer, Integer> map = new TreeMap<>();
        for (int x : hand) map.put(x, map.getOrDefault(x, 0) + 1);
        while (!map.isEmpty()) {
            int st = map.firstKey();
            for (int x = st; x < st + groupSize; x++) {
                Integer cnt = map.get(x);
                if (cnt == null) return false;
                if (cnt == 1) map.remove(x);
                else map.put(x, cnt - 1);
            }
        }
        return true;
    }
}
