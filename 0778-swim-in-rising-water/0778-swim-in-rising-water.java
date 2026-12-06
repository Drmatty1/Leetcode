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
    int sol_1(int[][] grid) {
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

    int sol_2(int[][] grid) {
        int n = grid.length;

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[2], b[2])
        );
        pq.offer(new int[]{0, 0, grid[0][0]});
        boolean [][]vis = new boolean[n][n];
        vis[0][0] = true;

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int r = curr[0];
            int c = curr[1];
            int time = curr[2];

            if (r == n - 1 && c == n - 1) return time;

            for (int[] d : dirs) {

                int nr = r + d[0];
                int nc = c + d[1];

                if (nr < 0 || nc < 0 ||nr >= n || nc >= n || vis[nr][nc])
                    continue;

                int newTime = Math.max(time,grid[nr][nc]);

                vis[nr][nc] = true;
                pq.offer(new int[]{nr, nc, newTime});
                
            }
        }

        return -1;
    }

    int sol_3(int[][] grid) {

        int n = grid.length;

        int[][] dist = new int[n][n];

        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        int[][] dirs = {
            {0, 1}, {0, -1},
            {1, 0}, {-1, 0}
        };

        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (a, b) -> Integer.compare(a[2], b[2])
        );

        dist[0][0] = grid[0][0];

        pq.offer(new int[]{0, 0, grid[0][0]});

        while (!pq.isEmpty()) {

            int[] curr = pq.poll();

            int r = curr[0];
            int c = curr[1];
            int time = curr[2];

            if (time > dist[r][c]) continue;

            if (r == n - 1 && c == n - 1) {
                return time;
            }

            for (int[] d : dirs) {

                int nr = r + d[0];
                int nc = c + d[1];

                if (nr < 0 || nc < 0 ||
                    nr >= n || nc >= n) {
                    continue;
                }

                int newTime = Math.max(
                    time,
                    grid[nr][nc]
                );

                if (newTime < dist[nr][nc]) {

                    dist[nr][nc] = newTime;

                    pq.offer(new int[]{
                        nr, nc, newTime
                    });
                }
            }
        }

        return -1;
    }

    public int swimInWater(int[][] grid) {
        return sol_2(grid);
    }
}
// 3 2
// 1 0