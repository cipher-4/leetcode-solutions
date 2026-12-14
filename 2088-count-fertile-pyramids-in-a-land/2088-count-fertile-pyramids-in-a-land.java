class Solution {
    public int countPyramids(int[][] grid) {

        int [][] copy = new int[grid.length][];
        for(int i=0; i<grid.length; i++)
        {
            copy[i] = grid[i].clone();
        }

        int cI = countInv(copy);
        
        int [][] rev = new int[grid.length][];
        for(int i=0; i<grid.length; i++)
        {
            rev[i] = grid[grid.length-i-1].clone();
        }
       
        int cN = countInv(rev);

        return cI + cN;
    }
    static int countInv(int [][] grid)
    {
        int r = grid.length;
        int c = grid[0].length;
        int res=0;

        for(int i=1; i<r; i++)
        {
            for(int j=1; j<c-1; j++)
            {
                if(grid[i][j] != 0 && grid[i-1][j] != 0)
                {
                    grid[i][j] = Math.min(grid[i-1][j-1], grid[i-1][j+1]) + 1;
                    res += grid[i][j] -1;
                }
            }
        }
        return res;
    }
}