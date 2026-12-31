class Solution {

    class TrieNode {
        TrieNode[] child = new TrieNode[26];
        boolean isEnd;
    }

    TrieNode root = new TrieNode();

    void insert(String word) {

        TrieNode curr = root;

        for (char c : word.toCharArray()) {

            int idx = c - 'a';

            if (curr.child[idx] == null) {
                curr.child[idx] = new TrieNode();
            }

            curr = curr.child[idx];
        }

        curr.isEnd = true;
    }

    public int minExtraChar(String s, String[] dictionary) {

        for (String word : dictionary) {
            insert(word);
        }

        int n = s.length();
        int[] dp = new int[n + 1];

        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int i = 0; i < n; i++) {

            // Choice 1: Skip current character.
            dp[i + 1] = Math.min(dp[i + 1], dp[i] + 1);

            // Choice 2: Find dictionary words starting at i.
            TrieNode curr = root;

            for (int j = i; j < n; j++) {

                int idx = s.charAt(j) - 'a';

                if (curr.child[idx] == null) {
                    break;
                }

                curr = curr.child[idx];

                if (curr.isEnd) {
                    dp[j + 1] = Math.min(dp[j + 1], dp[i]);
                }
            }
        }

        return dp[n];
    }
}

/**
class Solution {
    public int minExtraChar(String s, String[] dictionary) {
        Set<String> set = new HashSet<>(Arrays.asList(dictionary));

        int n = s.length();
        int[] dp = new int[n + 1];

        for (int i = 1; i <= n; i++) {

            // Choice 1: Current character is extra.
            dp[i] = dp[i - 1] + 1;

            // Choice 2: Find a dictionary word ending at i-1.
            for (int j = 0; j < i; j++) {

                String sub = s.substring(j, i);

                if (set.contains(sub)) {
                    dp[i] = Math.min(dp[i], dp[j]);
                }
            }
        }

        return dp[n];
    }
}

 */