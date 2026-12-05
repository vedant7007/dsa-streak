class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();
        for (char c : s.toCharArray()) {
            int n = st.length();
            if (n > 0) {
                int d = Math.abs(st.charAt(n - 1) - c);
                if (d == 1 || d == 25) {
                    st.deleteCharAt(n - 1);
                    continue;
                }
            }
            st.append(c);
        }
        return st.toString();
    }
}
