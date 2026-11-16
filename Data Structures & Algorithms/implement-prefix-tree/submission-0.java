class PrefixTree {
    TrieNode root;

    public PrefixTree() {
         this.root = new TrieNode();
    }

    public void insert(String word) {
        if(word == null || word.length() == 0) {
            return;
        }
        TrieNode curr = root;
        for(char c : word.toCharArray()) {
            curr.children.putIfAbsent(c, new TrieNode());
            curr = curr.children.get(c);
        }
        curr.end = true;
    }

    public boolean search(String word) {
        if(word == null || word.length() == 0) {
            return false;
        }

        TrieNode curr = root;
        for(char c : word.toCharArray()) {
            if(!curr.children.containsKey(c)) {
                return false;
            }
            curr = curr.children.get(c);
        }
        return curr.end;
    }

    public boolean startsWith(String prefix) {
        if(prefix == null || prefix.length() == 0) {
            return false;
        }

        TrieNode curr = root;
        for(char c : prefix.toCharArray()) {
            if(!curr.children.containsKey(c)) {
                return false;
            }
            curr = curr.children.get(c);
        }
        return true;
    }
}

public class TrieNode {
    Map<Character, TrieNode> children;
    boolean end;

    public TrieNode() {
       this.children = new HashMap<>();
       this.end = false; 
    }
}
