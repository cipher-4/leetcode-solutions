/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode(int x) { val = x; }
 * }
 */
class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {

        List<TreeNode> rp = new ArrayList<>();
        List<TreeNode> rq = new ArrayList<>();
        findPath(root,p.val,rp); 
        findPath(root,q.val,rq);

        TreeNode ans = null;

        for(int i=0; i<Math.min(rp.size(),rq.size()); i++)
        {
            if(rp.get(i).equals(rq.get(i)))
            {
                ans = rp.get(i);
            }
            else
            {
                break;
            }
        }
        return ans;
    }
    
    static boolean findPath(TreeNode root, int d, List<TreeNode> res)
    {
        
        if(root == null)
        {
            return false;
        }

        res.add(root);

        if(root.val == d)
        {
            return true;
        }
        if(findPath(root.left,d,res) || findPath(root.right,d,res))
        {
            return true;
        }
        res.remove(res.size()-1);
        return false;
    }
}