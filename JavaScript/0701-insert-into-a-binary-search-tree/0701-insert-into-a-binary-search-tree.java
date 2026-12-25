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
    public TreeNode helper(TreeNode root, int val, TreeNode node) {
        if(root == null) return root;

        if(val > root.val){
          if(root.right == null) root.right = node;  
          helper(root.right, val, node);
        }
        else if(val < root.val) {
          if(root.left == null) root.left = node;
          helper(root.left, val, node);
        }

        return root;
    }
    public TreeNode insertIntoBST(TreeNode root, int val) {
       TreeNode node = new TreeNode(val);

       if(root == null) return node;

       return helper(root, val, node);
    }
}