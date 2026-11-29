class Solution {

    private static class Node {
        Node[] children = new Node[26];
        boolean eow = false;
    }

    private final Node root = new Node();
    private String ans = "";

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

    public String longestWord(String[] words) {
        for (String word : words) {
            insert(word);
        }

        dfs(root, new StringBuilder());
        return ans;
    }

    private void dfs(Node current, StringBuilder temp) {
        for (int i = 0; i < 26; i++) {
            if (current.children[i] != null && current.children[i].eow) {
                temp.append((char) ('a' + i));

                if (temp.length() > ans.length()) {
                    ans = temp.toString();
                }

                dfs(current.children[i], temp);
                temp.deleteCharAt(temp.length() - 1);
            }
        }
    }
}