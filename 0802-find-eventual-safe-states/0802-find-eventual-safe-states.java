class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {

        int n = graph.length;
        boolean [] vis = new boolean[n];
        boolean [] path = new boolean[n];
        boolean[] safe = new boolean[n];

        for(int i=0; i<n; i++)
        {
            if(!vis[i])
                detect(i,vis,path,safe,graph);
        }

        ArrayList<Integer> res = new ArrayList<>();

        for(int i=0; i<safe.length; i++)
        {
            if(safe[i])
                res.add(i);
        }
        return res;
    }
    static boolean detect(int node, boolean [] vis, boolean [] path, boolean [] safe,int[][] grid)
    {
        vis[node] = true;
        path[node] = true;

        for(int nei : grid[node])
        {
            if(!vis[nei])
            {
                if(detect(nei,vis,path,safe,grid))
                {
                    path[node] = false;
                    return true;
                }
            }
            else if(path[nei] == true)
            {
                path[node] = false;
                return true;
            }
            else if(!safe[nei] == true)
            {
                path[node] = false;
                return true;
            }
        }
        path[node] = false;
        safe[node] = true;
        return false;
    }
}