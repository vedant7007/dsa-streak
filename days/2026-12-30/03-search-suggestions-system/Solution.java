import java.util.*;

class Solution {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        Arrays.sort(products);
        List<List<String>> res = new ArrayList<>();
        int l = 0, r = products.length - 1;
        for (int i = 0; i < searchWord.length(); i++) {
            char c = searchWord.charAt(i);
            while (l <= r && (products[l].length() <= i || products[l].charAt(i) != c)) l++;
            while (l <= r && (products[r].length() <= i || products[r].charAt(i) != c)) r--;
            List<String> cur = new ArrayList<>();
            for (int j = l; j <= r && j < l + 3; j++) cur.add(products[j]);
            res.add(cur);
        }
        return res;
    }
}
