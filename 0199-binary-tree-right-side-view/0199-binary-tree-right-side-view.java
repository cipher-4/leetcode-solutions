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
    public List<Integer> rightSideView(TreeNode root) {

        List<List<Integer>> res = level(root);
        List<Integer> ans = new ArrayList<>();

        for(List<Integer> x : res)
        {
            for(int i=0; i<=x.size(); i++)
            {
                if(i==x.size())
                {
                    ans.add(x.get(i-1));
                }
            }
        }
        return ans;
    }
    static List<List<Integer>> level(TreeNode root)
    {
        List<List<Integer>> res = new ArrayList<>();
        if(root == null)
        {
            return res;
        }
        
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);

        while(!q.isEmpty())
        {
            int s = q.size();
            List<Integer> curr = new ArrayList<>();

            for(int i=0; i<s; i++)
            {
                TreeNode node = q.poll();
                if(node.left != null)
                {
                    q.add(node.left);
                }
                if(node.right != null)
                {
                    q.add(node.right);
                }
                curr.add(node.val);
            }
            res.add(curr);
        }
        return res;
    }
}