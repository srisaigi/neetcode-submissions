class TrieNode {
    TrieNode[] children = new TrieNode[26];
    String word = null;
}
class Solution {
    TrieNode root = new TrieNode();
    private void insert(String word){
        TrieNode curr = root;
        for(char c : word.toCharArray()){
            int idx = c - 'a';
            if(curr.children[idx] == null){
                curr.children[idx] = new TrieNode();
            }
            curr = curr.children[idx];
        }
        curr.word = word;
    }
    public List<String> findWords(char[][] board, String[] words) {
        for(String w : words){
            insert(w);
        }
        int m = board.length;
        int n = board[0].length;
        List<String> a = new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j =0;j<n;j++){
                dfs(board,i,j,root,a);
                }
            }
        return a;
    }
    private void dfs(char[][] board,int i,int j,TrieNode node,List<String> a){
        int m = board.length;
        int n = board[0].length;
        if(i < 0 || j < 0 || i >= m || j >= n || board[i][j] == '#'){
            return;
        }
        char c = board[i][j];
        int idx = c - 'a';
        if(node.children[idx] == null){
            return;
        }
        node = node.children[idx];
        if(node.word != null){
            a.add(node.word);
            node.word = null;
        }
        board[i][j] = '#';
        dfs(board,i+1,j,node,a);
        dfs(board,i,j+1,node,a);
        dfs(board,i-1,j,node,a);
        dfs(board,i,j-1,node,a);
        board[i][j] = c;
    }
}