import java.util.List;

class Solution {

    private static class Node {
        Node[] children = new Node[26];
        boolean eow = false;
    }

    private final Node root = new Node();
    private Boolean[] memo;

    private void insert(String word) {
        Node current = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (current.children[idx] == null) {
                current.children[idx] = new Node();
            }
            current = current.children[idx];
        }
        current.eow = true;
    }

    public boolean wordBreak(String s, List<String> wordDict) {
        for (String word : wordDict) {
            insert(word);
        }

        memo = new Boolean[s.length()];
        return canBreak(s, 0);
    }

    private boolean canBreak(String s, int start) {
        if (start == s.length()) {
            return true;
        }

        if (memo[start] != null) {
            return memo[start];
        }

        Node current = root;
        for (int i = start; i < s.length(); i++) {
            int idx = s.charAt(i) - 'a';

            if (current.children[idx] == null) {
                break;
            }

            current = current.children[idx];

            if (current.eow && canBreak(s, i + 1)) {
                return memo[start] = true;
            }
        }

        return memo[start] = false;
    }
}