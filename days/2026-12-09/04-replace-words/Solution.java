import java.util.*;

class Solution {
    class Node {
        Node[] ch = new Node[26];
        boolean end;
    }

    public String replaceWords(List<String> dictionary, String sentence) {
        Node root = new Node();
        for (String w : dictionary) {
            Node cur = root;
            for (char c : w.toCharArray()) {
                if (cur.ch[c - 'a'] == null) cur.ch[c - 'a'] = new Node();
                cur = cur.ch[c - 'a'];
            }
            cur.end = true;
        }
        StringBuilder sb = new StringBuilder();
        for (String w : sentence.split(" ")) {
            if (sb.length() > 0) sb.append(' ');
            Node cur = root;
            int i = 0;
            while (i < w.length() && cur.ch[w.charAt(i) - 'a'] != null && !cur.end) {
                cur = cur.ch[w.charAt(i) - 'a'];
                i++;
            }
            sb.append(cur.end ? w.substring(0, i) : w);
        }
        return sb.toString();
    }
}
