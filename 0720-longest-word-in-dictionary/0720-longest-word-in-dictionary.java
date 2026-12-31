class Solution {
    public String longestWord(String[] words) {

        Arrays.sort(words);

        Set<String> set = new HashSet<>();
        set.add("");

        String ans = "";

        for (String word : words) {

            String prefix = word.substring(0, word.length() - 1);

            if (set.contains(prefix)) {

                set.add(word);

                if (word.length() > ans.length()) {
                    ans = word;
                }
            }
        }

        return ans;
    }
}