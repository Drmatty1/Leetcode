class Solution {
    boolean dist(String a, String b){
        int d = 0;
        for(int i=0; i<a.length(); i++){
            if( a.charAt(i) != b.charAt(i) )d++;
            if(d > 1) return false;
        }
        return (d==1);
    }
    int sol1(String beginWord, String endWord, List<String> wordList){
        int t = -1;
        for(int i=0; i<wordList.size(); i++)
            if(wordList.get(i).equals(endWord)) t=i;
        if(t == -1) return 0;

        int l = wordList.size();
        wordList.add(beginWord);

        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0; i<=l; i++)adj.add(new ArrayList<>());

        for(int i=0; i<l; i++){
            for(int j=i+1; j<=l; j++){
                String a = wordList.get(i), b = wordList.get(j);
                if(dist(a,b)){
                    adj.get(i).add(j);
                    adj.get(j).add(i);
                }
            }
        }

        
        int count = 2;
        Queue<Integer> q = new ArrayDeque<>();
        boolean []vis = new boolean[l+1];

        q.add(l);
        vis[l] = true;

        while(!q.isEmpty()){
            
            int s = q.size();
            for(int i = 0; i<s; i++){
                
                int curr = q.poll();
                for( int n: adj.get(curr)){
                    if(n == t) return count;
                    if(vis[n] == false){
                        q.add(n);
                        vis[n] = true;
                    }
                }
            }
            count++;
        }

        return 0;

    }

    int sol_OP(String beginWord, String endWord, List<String> wordList) {
       
        Set<String> set = new HashSet(wordList);
        if( !set.contains(endWord)) return 0;

        int count = 1;
        Queue<String> q = new ArrayDeque<>();
        Set<String> vis = new HashSet<>();

        q.add(beginWord);

        while(!q.isEmpty()){
            
            int s = q.size();
            for(int i = 0; i<s; i++){
                
                String curr = q.poll();
                if(curr.equals(endWord)) return count;
                
                char []arr = curr.toCharArray();

                for( int j= 0; j<curr.length(); j++){
                    
                    char prev = arr[j];

                    for(int k='a'; k<='z'; k++){

                        arr[j] = (char)k;
                        String temp = new String(arr);
                        if(set.contains(temp) && !vis.contains(temp)){
                            q.add(temp);
                            vis.add(temp);
                        }
                        arr[j] = prev;
                    }
                }
                
            }
            count++;
        }

        return 0;

    }

    int sol_OP_2Way(String beginWord, String endWord, List<String> wordList) {
        HashSet<String> set = new HashSet<>(wordList);
        if (!set.contains(endWord)) return 0;

        HashSet<String> begin = new HashSet<>();
        HashSet<String> end = new HashSet<>();
        HashSet<String> vis = new HashSet<>();

        begin.add(beginWord);
        end.add(endWord);
        vis.add(beginWord);
        vis.add(endWord);

        int step = 1;

        while (!begin.isEmpty() && !end.isEmpty()) {
            if (begin.size() > end.size()) {
                HashSet<String> temp = begin;
                begin = end;
                end = temp;
            }

            HashSet<String> nextLevel = new HashSet<>();
            step++; // Counting the next level we are about to generate

            for (String curr : begin) {
                char[] chars = curr.toCharArray();

                for (int i = 0; i < chars.length; i++) {
                    char original = chars[i];

                    for (char c = 'a'; c <= 'z'; c++) {
                        if (c == original) continue;
                        chars[i] = c;

                        String next = new String(chars);

                        
                        if (end.contains(next)) return step;

                        if (set.contains(next) && !vis.contains(next)) {
                            vis.add(next);
                            nextLevel.add(next);
                        }
                    }
                    chars[i] = original;
                }
            }

            begin = nextLevel;
        }

        return 0;
    }


    public int ladderLength(String beginWord, String endWord, List<String> wordList) {
       
        return sol_OP_2Way(beginWord, endWord, wordList);
    }
}