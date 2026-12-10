class Solution {
    int [][]dirs = {{0,1},{0,-1},{1,0},{-1,0}};
    int n;
    // Map<Integer,Integer> dsu ;

    int dfs(int [][]a, int i, int j, int key){

        a[i][j] = -1;    
        int ans = 1;
        // dsu.put(i*n+j,key);
        a[i][j] = key;

        for(int []d: dirs){
            int ni = i+d[0], nj = j+d[1];
            if(ni<0 || ni>=n || nj<0 || nj>=n || a[ni][nj] != 1)
                continue;
            ans += dfs(a,ni,nj,key);
        }

        return ans;
    }
    public int largestIsland(int[][] grid) {
        this.n = grid.length;
        List<Integer> areas = new ArrayList<>();
        areas.add(0);

        int ans = 0;
        int key = 2;

        for(int i=0; i<n ; i++){
            for(int j=0; j<n; j++){

                if(grid[i][j] == 1){

                    int area = dfs(grid,i,j,key);

                    areas.add(area);
                    ans = Math.max(ans,area);

                    key++;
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
                        
                        int neighborId = grid[ni][nj];

                        if (neighborId > 1 &&
                            keys.add(neighborId)) {
                            temp += areas.get(neighborId - 1);
                        }

                    }

                    ans = Math.max(ans,temp);
                }
            }
        }
        return ans;
    }
}