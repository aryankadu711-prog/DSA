class Solution {
    public int[][] findFarmland(int[][] grid) {
        int a= grid.length;
        int b=grid[0].length;
        boolean[][] vis = new boolean[a][b];
        List<int[] > ans= new ArrayList<>();
        for (int i = 0; i < a; i++) {
            for (int j = 0; j < b; j++) {
                if (grid[i][j] == 1 && !vis[i][j]) {
                    int[] maxCoord = new int[]{i, j}; 
                    dfs(grid, vis, i, j, a, b, maxCoord);
                    ans.add(new int[]{i, j, maxCoord[0], maxCoord[1]});
                }
            }
        }

        return ans.toArray(new int[ans.size()][]);

    }
    int[][] directions = {{1, 0}, {-1, 0}, {0, -1}, {0, 1}};

    public void dfs(int[][] grid, boolean[][] vis, int m, int n,  int a, int b,int[] maxCoord){
        vis[m][n]=true;
        maxCoord[0] = Math.max(maxCoord[0], m);
        maxCoord[1] = Math.max(maxCoord[1], n);
        for(int[] neigh: directions){
            int new_m=m+neigh[0];
            int new_n=n+neigh[1];
            if(new_n>=0 && new_n<b&& new_m>=0 && new_m<a&& grid[new_m][new_n]==1 && !vis[new_m][new_n]){
                dfs(grid,vis,new_m,new_n,a,b,maxCoord);
            }
        }
    }

}