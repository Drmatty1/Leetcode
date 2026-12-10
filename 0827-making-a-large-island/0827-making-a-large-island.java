class Solution {
    int [][]dirs = {{0,1},{0,-1},{1,0},{-1,0}};
    int n;
    Map<Integer,Integer> dsu ;

    int dfs(int [][]a, int i, int j, int key){

        a[i][j] = -1;    
        int ans = 1;
        dsu.put(i*n+j,key);

        for(int []d: dirs){
            int ni = i+d[0], nj = j+d[1];
            if(ni<0 || ni>=n || nj<0 || nj>=n || a[ni][nj] <= 0)
                continue;
            ans += dfs(a,ni,nj,key);
        }

        return ans;
    }
    public int largestIsland(int[][] grid) {
        this.n = grid.length;
        Map<Integer,Integer> map = new HashMap<>();
        dsu = new HashMap<>();

        int ans = 0;
        int key = 0;
        for(int i=0; i<n ; i++){
            for(int j=0; j<n; j++){
                if(grid[i][j] == 1){
                    int area = dfs(grid,i,j,key);
                    // System.out.println(area+" "+key);
                    map.put(key,area);
                    key++;
                    ans = Math.max(ans,area);
                }
            }
        }

        // for(Map.Entry<Integer,Integer> e: dsu.entrySet()){
        //     System.out.println(e.getKey()+"--"+e.getValue());
        // }

        // for(int i=0; i<n ; i++){
        //     for(int j=0; j<n; j++){
        //         System.out.print(grid[i][j]+" # ");
        //     }
        //     System.out.println();
        // }


        for(int i=0; i<n ; i++){
            for(int j=0; j<n; j++){

                if(grid[i][j] == 0){
                    Set<Integer> keys = new HashSet<>();
                    int temp = 1;
                    for(int []d: dirs){
                        int ni = i+d[0], nj = j+d[1];
                        if(ni<0 || ni>=n || nj<0 || nj>=n )continue;
                        
                        keys.add(dsu.getOrDefault(ni*n+nj,-1));
                    }
                    for(int k: keys){ 
                        if(k != -1) temp += map.get(k);
                        // System.out.println(temp+" "+k);
                    }
                    ans = Math.max(ans,temp);
                }
            }
        }

        // System.out.println(dsu.getOrDefault(0,-1));
        // System.out.println(dsu.getOrDefault(1,-1));
        // System.out.println(dsu.getOrDefault(2,-1));
        // System.out.println(dsu.getOrDefault(3,-1));

        return ans;
    }
}