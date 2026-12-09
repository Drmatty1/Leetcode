class Solution {
    public int minMutation(String startGene, String endGene, String[] bank) {
        Set<String> set = new HashSet<>();
        for(String w: bank) set.add(w);

        Set<String> vis = new HashSet<>();
        vis.add(startGene);
        Set<String> currLevel = new HashSet<>();
        currLevel.add(startGene);

        char []arr = {'A','C','G','T'};
        int ans = 0;

        while(!currLevel.isEmpty()){
            Set<String> nextLevel = new HashSet<>();

            for(String w: currLevel){

                char []curr = w.toCharArray();
                if(w.equals(endGene)) return ans;

                for(int j=0; j<curr.length; j++){
                    char original = curr[j];
                    for(char c: arr){
                        curr[j] = c;
                        String temp = new String(curr);
                        if(!vis.contains(temp) && set.contains(temp)){
                            nextLevel.add(temp);
                        }
                    }
                    curr[j] = original;
                }
            }
            ans++;
            vis.addAll(nextLevel);
            currLevel = nextLevel;
        }

        return -1;
    }
}