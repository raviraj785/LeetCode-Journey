class Solution {
    static class Node {
        Node[] children = new Node[26];
        int freq = 0;
    }

    private Node root = new Node();

    private void insert(String word) {
        Node curr = root;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            if (curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx];
            curr.freq++;
        }
    }

    private int getScore(String word) {
        Node curr = root;
        int score = 0;
        for (int i = 0; i < word.length(); i++) {
            int idx = word.charAt(i) - 'a';
            curr = curr.children[idx];
            score += curr.freq;
        }
        return score;
    }

    public int[] sumPrefixScores(String[] words) {
        for (String word : words) {
            insert(word);
        }

        int[] ans = new int[words.length];
        for (int i = 0; i < words.length; i++) {
            ans[i] = getScore(words[i]);
        }
        return ans;
    }
}