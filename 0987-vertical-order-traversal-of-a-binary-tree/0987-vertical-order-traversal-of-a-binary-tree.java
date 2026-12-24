/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    public List<List<Integer>> verticalTraversal(TreeNode root) {

        Queue<Info> q = new LinkedList<>();
        q.add(new Info(root,0,0));

        List<int[]> nodes = new ArrayList<>();

        while(!q.isEmpty())
        {
            Info curr = q.poll();
            TreeNode node = curr.node;
            int row = curr.r;
            int col = curr.c;

            nodes.add(new int[]{row,col,node.val});
            if(node.left != null)
            {
                q.add(new Info(node.left,row+1,col-1));
            }
            if(node.right != null)
            {
                q.add(new Info(node.right,row+1,col+1));
            }
        }
        
        nodes.sort((a,b) -> {
            if(a[1] != b[1])
            {
                return Integer.compare(a[1],b[1]);
            }
            if(a[0] != b[0])
            {
                return Integer.compare(a[0],b[0]);
            }
            return Integer.compare(a[2],b[2]);
        });

        List<List<Integer>> res = new ArrayList<>();
        int pc = Integer.MIN_VALUE;

        for(int [] x : nodes)
        {
            int r = x[0];
            int c = x[1];
            int v = x[2];
            if(c != pc)
            {
                res.add(new ArrayList<>());
                pc = c;
            }
            res.get(res.size()-1).add(v);
        }
        return res;
    }
}
class Info
{
    TreeNode node;
    int r;
    int c;
    Info(TreeNode node, int r, int c)
    {
        this.node = node;
        this.r = r;
        this.c = c;
    }
}