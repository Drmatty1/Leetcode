class Solution {
    public int[][] findFarmland(int[][] land) {
        
        List<int[]> arr = new ArrayList<>();
        int m = land.length, n = land[0].length;
        for(int i=0; i<m; i++){
            for(int j=0; j<n; j++){
                if(land[i][j] == 0) continue;

                int x = i, y = j;

                for(int p = i; p<m; p++){
                    if(land[p][j] == 0 ) break;

                    for(int q = j; q<n; q++){
                        if(land[p][q] == 0) break;
                        x = Math.max(x,p);
                        y = Math.max(y,q);
                        land[p][q] = 0;
                    }
                }
                arr.add(new int[]{i,j,x,y});
            }
        }
        
        int l = arr.size();
        int [][]ans = new int[l][4];
        for(int i=0; i<l; i++) ans[i] = arr.get(i);

        return ans;
    }
}