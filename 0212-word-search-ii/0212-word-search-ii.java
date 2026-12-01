class Solution {

    class TrieNode {
        TrieNode[] children = new TrieNode[26];
        String word = null;
    }

    TrieNode root = new TrieNode();

    public List<String> findWords(char[][] board, String[] words) {

        for (String word : words) {
            insert(word);
        }

        List<String> result = new ArrayList<>();

        int m = board.length;
        int n = board[0].length;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                dfs(board, i, j, root, result);
            }
        }

        return result;
    }

    private void insert(String word) {
        TrieNode node = root;

        for (char ch : word.toCharArray()) {
            int index = ch - 'a';

            if (node.children[index] == null) {
                node.children[index] = new TrieNode();
            }

            node = node.children[index];
        }

        node.word = word;
    }

    private void dfs(char[][] board, int i, int j,
                     TrieNode node, List<String> result) {

        if (i < 0 || j < 0 || i >= board.length ||
            j >= board[0].length || board[i][j] == '#') {
            return;
        }

        char ch = board[i][j];
        TrieNode child = node.children[ch - 'a'];

        if (child == null) {
            return;
        }

        if (child.word != null) {
            result.add(child.word);
            child.word = null;
        }

        board[i][j] = '#';

        dfs(board, i + 1, j, child, result);
        dfs(board, i - 1, j, child, result);
        dfs(board, i, j + 1, child, result);
        dfs(board, i, j - 1, child, result);

        board[i][j] = ch;
    }
}