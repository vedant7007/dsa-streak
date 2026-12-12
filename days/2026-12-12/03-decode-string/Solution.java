import java.util.*;

class Solution {
    public String decodeString(String s) {
        Stack<Integer> cnt = new Stack<>();
        Stack<StringBuilder> st = new Stack<>();
        StringBuilder cur = new StringBuilder();
        int k = 0;
        for (char c : s.toCharArray()) {
            if (Character.isDigit(c)) {
                k = k * 10 + (c - '0');
            } else if (c == '[') {
                cnt.push(k);
                st.push(cur);
                cur = new StringBuilder();
                k = 0;
            } else if (c == ']') {
                StringBuilder prev = st.pop();
                int t = cnt.pop();
                for (int i = 0; i < t; i++) prev.append(cur);
                cur = prev;
            } else {
                cur.append(c);
            }
        }
        return cur.toString();
    }
}
