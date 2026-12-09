class Solution {
    public int shortestPathBinaryMatrix(int[][] grid) {
        int n = grid.length;
        if(grid[0][0] == 1) return -1;

        Queue<int[]> q = new ArrayDeque<>();

        int [][]dirs = {{0,1},{0,-1},{1,0},{-1,0},{1,1},{-1,-1},{1,-1},{-1,1}};

        q.add(new int[]{0,0});
        boolean []vis= new boolean[n*n];
        vis[0] = true;
        int length = 1;

        while(!q.isEmpty()){

            int size = q.size();

            while(size-->0){

                int []curr = q.poll();
                int i = curr[0], j = curr[1];

                if(i==n-1 && j==n-1) return length;

                for(int []d: dirs){

                    int ni = i+d[0], nj = j+d[1];

                    if(ni<0 || ni>=n || nj<0 || nj>=n || vis[ni*n+nj] || grid[ni][nj] == 1)
                        continue;

                    q.add(new int[]{ni,nj});
                    vis[ni*n+nj] = true;
                }
            }
            length++;
        }

        return -1;
    }
}