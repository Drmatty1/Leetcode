class Solution {
    public int openLock(String[] deadends, String target) {

        Set<String> set = new HashSet<>();
        for(String w: deadends) set.add(w);

        if(set.contains("0000")) return -1;

        Set<String> currLevel = new HashSet<>();
        currLevel.add("0000");
        set.add("0000");

        int ans = 0;

        while(!currLevel.isEmpty()){
            Set<String> nextLevel = new HashSet<>();
            
            set.addAll(currLevel);

            for(String w: currLevel){

                char []curr = w.toCharArray();
                if(w.equals(target)) return ans;

                for(int j=0; j<curr.length; j++){

                    char original = curr[j];
                    for(int i=-1; i<=1; i+=1){
                        if(i==0) continue;

                        curr[j] = (char)('0' + (original - '0' + i + 10) % 10);
                        String temp = new String(curr);
                
                        if(!set.contains(temp)){
                            nextLevel.add(temp);
                        }
                        // if(set.add(temp)) {
                        //     nextLevel.add(temp);
                        // }
                    }
                    curr[j] = original;
                }
            }
            ans++;
            currLevel = nextLevel;
            
        }

        return -1;
    }
}