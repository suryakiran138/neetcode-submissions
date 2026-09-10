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
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(q.val<p.val){
            TreeNode tmp = p;
            p = q;
            q = tmp;
        }
        if(root==p) return p;
        else if(root==q) return q;
        else if(q.val<root.val) return lowestCommonAncestor(root.left,p,q);
        else if(p.val>root.val) return lowestCommonAncestor(root.right,p,q);
        else return root;
    }

    
}
