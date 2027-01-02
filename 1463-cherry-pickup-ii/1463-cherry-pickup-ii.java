class Solution {
    int sol(int[][] grid) {
        // int inf = 100000000;
        int r = grid.length, c = grid[0].length;
        int [][][]dp = new int[r][c][c];
        for(int i=0; i<r; i++){
            for(int j=0; j<c; j++) Arrays.fill(dp[i][j],-1);
        }

        dp[0][0][c-1] = grid[0][0]+grid[0][c-1];

        for(int i=1; i<r; i++){
            
            for(int c1=0; c1<c; c1++){
                for(int c2=0; c2<c; c2++){
                    // robo1 could Have come from c1-1,c1,c1+1
                    // same for robo2 , So total 3*3 -> 9 ways 
                    int best = -1;
                    for(int x=-1; x<=1; x++){
                        for(int y=-1; y<=1; y++){
                            if(c1+x>=0 && c1+x<c && c2+y>=0 && c2+y<c && dp[i-1][c1+x][c2+y] != -1){
                                best = Math.max(dp[i-1][c1+x][c2+y],best);
                            }
                        }
                    }
                    if(best != -1)
                        dp[i][c1][c2] = best+(c1==c2?grid[i][c1]:(grid[i][c1]+grid[i][c2]));
                }
            }
        }

        int ans = 0;
        for(int c1=0; c1<c; c1++){
            for(int c2=0; c2<c; c2++){
                ans = Math.max(ans,dp[r-1][c1][c2]);
            }
        }

        return ans;
    }
    
    //Space Optimized
    int sol1(int[][] grid) {
        int r = grid.length, c = grid[0].length;
       
        int [][]prev = new int[c][c];
        for(int j=0; j<c; j++) Arrays.fill(prev[j],-1);

        prev[0][c-1] = grid[0][0]+grid[0][c-1];

        for(int i=1; i<r; i++){

            int [][]curr = new int[c][c];
            for(int j=0; j<c; j++) Arrays.fill(curr[j],-1);

            for(int c1=0; c1<c; c1++){
                for(int c2=0; c2<c; c2++){
                    // robo1 could Have come from c1-1,c1,c1+1
                    // same for robo2 , So total 3*3 -> 9 ways 
                    int best = -1;
                    for(int x=-1; x<=1; x++){
                        for(int y=-1; y<=1; y++){
                            if(c1+x>=0 && c1+x<c && c2+y>=0 && c2+y<c && prev[c1+x][c2+y] != -1){
                                best = Math.max(prev[c1+x][c2+y],best);
                            }
                        }
                    }
                    if(best != -1)
                        curr[c1][c2] = best+(c1==c2?grid[i][c1]:(grid[i][c1]+grid[i][c2]));
                }
            }

            prev = curr;
        }

        int ans = 0;
        for(int c1=0; c1<c; c1++){
            for(int c2=0; c2<c; c2++){
                ans = Math.max(ans,prev[c1][c2]);
            }
        }

        return ans;
    }
    public int cherryPickup(int[][] grid) {
       return sol1(grid);
    }
}