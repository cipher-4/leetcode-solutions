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

    Set<Integer> s = new HashSet<>();

    public boolean findTarget(TreeNode root, int k) {

        if(root == null)
        {
            return false;
        }
        
        int d = k - root.val;
        if(s.contains(d))
        {
            return true;
        }
        s.add(root.val);

        return findTarget(root.left,k) || findTarget(root.right,k);
    }
}