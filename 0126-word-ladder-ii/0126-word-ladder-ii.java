class Solution {

    Set<String> set;
    Map<String, List<String>> parents;
    List<List<String>> ans;

    // BFS: Store all shortest-path parents
    void bfs(String begin, String end) {

        Set<String> currentLevel = new HashSet<>();
        currentLevel.add(begin);

        Set<String> visited = new HashSet<>();
        visited.add(begin);

        boolean found = false;

        while (!currentLevel.isEmpty() && !found) {

            Set<String> nextLevel = new HashSet<>();
            // here we can elimite visited by using
            // set.removeAll(currLevel);

            for (String curr: currentLevel) {
                char[] arr = curr.toCharArray();

                for (int j = 0; j < arr.length; j++) {

                    char original = arr[j];
                    for (char k = 'a'; k <= 'z'; k++) {

                        if (k == original) continue;
                        arr[j] = k;
                        String temp = new String(arr);

                        if (set.contains(temp) && !visited.contains(temp)) {
                            parents.computeIfAbsent(temp, x -> new ArrayList<>()).add(curr);
                            nextLevel.add(temp) ;    
                        }
                    }
                    arr[j] = original;
                }
            }
            currentLevel = nextLevel;
            visited.addAll(nextLevel);

            if (nextLevel.contains(end)) {
                found = true;
            }
        }
    }

    // DFS: Generate all shortest paths
    void dfs(String curr, String begin, List<String> path) {

        if (curr.equals(begin)) {

            List<String> result = new ArrayList<>(path);
            Collections.reverse(result);

            ans.add(result);
            return;
        }

        for (String p : parents.getOrDefault(
                curr, new ArrayList<>())) {

            path.add(p);

            dfs(p, begin, path);

            path.remove(path.size() - 1);
        }
    }

    public List<List<String>> findLadders(
        String beginWord,
        String endWord,
        List<String> wordList) {

        ans = new ArrayList<>();
        set = new HashSet<>(wordList);
        parents = new HashMap<>();

        if (!set.contains(endWord)) return ans;


        // Step 1: BFS
        bfs(beginWord, endWord);

        // check path possbile!!
        if (!parents.containsKey(endWord)) return ans;

        // Step 2: DFS
        List<String> path = new ArrayList<>();
        path.add(endWord);
        dfs(endWord, beginWord, path);

        return ans;
    }
}