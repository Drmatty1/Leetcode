class Solution {
    int inf = (int)1e8;
    
    public int findTheCity(int n, int[][] edges, int distanceThreshold) {

        int [][]mat = new int[n][n];
        for(int i=0; i<n; i++) Arrays.fill(mat[i],inf);
        for(int i=0; i<n; i++) mat[i][i]=0;
        for(int []e: edges ){
            int u = e[0], v=e[1], w=e[2];
            mat[u][v] = w;
            mat[v][u] = w;
        }

        for(int k=0; k<n; k++){
            for(int i=0; i<n; i++){
                for(int j=0; j<n; j++){
                    mat[i][j] = Math.min(mat[i][j],mat[i][k]+mat[k][j]);
                }
            }
        }

        int min = inf;
        int res = -1;
        for(int i=0; i<n; i++){
            int count = -1;
            for(int j=0; j<n; j++){
                if(mat[i][j] <= distanceThreshold) count++;
            }
            if(count <= min){
                min = count ;
                res = i;
            }
        }

        return res;

    }
}