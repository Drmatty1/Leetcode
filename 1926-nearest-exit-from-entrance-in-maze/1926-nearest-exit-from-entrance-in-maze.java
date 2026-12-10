class Solution {
    public int nearestExit(char[][] maze, int[] entrance) {
        int m = maze.length, n = maze[0].length;
        int ans = 0;
        int [][] dirs = {{0,1},{0,-1},{1,0},{-1,0}};
        Queue<int[]> q = new ArrayDeque<>();
        Set<Integer> vis = new HashSet<>();
        int x = entrance[0], y = entrance[1];
        q.add(entrance);
        vis.add(x*n+y);

        while(!q.isEmpty()){

            int size = q.size();

            while(size-->0){
                int []curr=  q.poll();
                int i = curr[0], j =curr[1];

                if( (i==m-1 || j == n-1 || i==0 || j==0 ) && (i!=x || j!=y)) return ans;

                for(int []d: dirs){
                    int ni = i+d[0],  nj  = j+d[1];
                    if(ni<0 || ni>=m || nj<0 || nj>=n || maze[ni][nj] == '+' || vis.contains(ni*n+nj) )
                        continue;
                    
                    q.add(new int[]{ni,nj});
                    vis.add(ni*n+nj);
                }
            }
            ans++;
        }

        return -1;

    }
}