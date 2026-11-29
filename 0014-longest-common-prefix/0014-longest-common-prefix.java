class Solution {

    private static class Node {
        Node[] children = new Node[26];
        boolean eow = false;
        int childCount = 0;
    }

    private final Node root = new Node();

    private void insert(String word) {
        Node current = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (current.children[idx] == null) {
                current.children[idx] = new Node();
                current.childCount++;
            }
            current = current.children[idx];
        }
        current.eow = true;
    }

    public String longestCommonPrefix(String[] strs) {
        for (String s : strs) {
            if (s.isEmpty()) {
                return "";
            }
            insert(s);
        }

        StringBuilder prefix = new StringBuilder();
        Node current = root;

        while (current.childCount == 1 && !current.eow) {
            for (int i = 0; i < 26; i++) {
                if (current.children[i] != null) {
                    prefix.append((char) ('a' + i));
                    current = current.children[i];
                    break;
                }
            }
        }

        return prefix.toString();
    }
}