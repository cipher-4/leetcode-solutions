class Solution {
    public int[][] findFarmland(int[][] land) {

        int m = land.length;
        int n = land[0].length;

        boolean [][] vis = new boolean[m][n];

        ArrayList<int []> res = new ArrayList<>();

        for(int i=0; i<m; i++)
        {
            for(int j=0; j<n; j++)
            {
                if(vis[i][j] == false && land[i][j] == 1)
                {
                    int [] ans = dfs(i,j,vis,land);
                    res.add(ans);
                }
            }
        }
        return res.toArray(new int[res.size()][4]);

    }
    static int[] dfs(int r, int c, boolean [][] vis, int [][] grid)
    {
        int m= grid.length;
        int n = grid[0].length;

        if(r<0 || r>=m || c<0 || c>=n || vis[r][c] == true || grid[r][c] == 0)
        {
            return new int[]{Integer.MAX_VALUE,Integer.MAX_VALUE,Integer.MIN_VALUE,Integer.MIN_VALUE};
        }

        vis[r][c] = true;

        int minr = r;
        int minc = c;
        int maxr = r;
        int maxc = c;

        int [][] dir = {
            {-1,0},
            {1,0},
            {0,-1},
            {0,1}
        };
        
        for(int [] d : dir)
        {
            int nr = r+d[0];
            int nc = c+d[1];

            int [] ans = dfs(nr,nc,vis,grid);

            minr = Math.min(minr,ans[0]);
            minc = Math.min(minc,ans[1]);
            maxr = Math.max(maxr,ans[2]);
            maxc = Math.max(maxc,ans[3]);
        }
        return new int[]{minr,minc,maxr,maxc};
    }
}
