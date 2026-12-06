class Solution {
    int [][]dirs = {{0,1},{0,-1},{1,0},{-1,0}};
    boolean check(int [][]a, int t){
        if(a[0][0] > t) return false;
        int n = a.length;

        Queue<int[]> q = new ArrayDeque<>();
        q.add(new int[]{0,0});
        boolean []vis = new boolean[n*n];
        vis[a[0][0]] = true;

        while(!q.isEmpty()){
            int []c = q.poll();
            int i = c[0], j = c[1];
            if( i == n-1 && j == n-1 ) return true;

            for(int []d: dirs){
                int ni = i + d[0], nj = j+d[1];
                if(ni<0 || ni>=n || nj<0 || nj>=n || a[ni][nj]>t || vis[a[ni][nj]]){
                    continue;
                }
                q.add(new int[]{ni,nj});
                vis[a[ni][nj]] = true;
            }
            
        }

        return false;

    }

    public int swimInWater(int[][] grid) {
        int n = grid.length;
        int l = 0, h = n*n;
        int ps = -1;
        while(l<=h){
            int mid = (l+h)/2;
            if(check(grid,mid)){
                ps = mid;
                h = mid-1;
            }
            else l = mid+1;
        }
        return ps;
    }
}
// 3 2
// 1 0