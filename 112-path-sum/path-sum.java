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
    public boolean hasPathSum(TreeNode root, int targetSum) {
        return ps(root,targetSum,0);
    }
    public boolean ps(TreeNode root, int targetSum,int sum){
        if(root==null){
            return false;
        }
        if(root.left==null && root.right==null && (sum+root.val)==targetSum){
            return true;
        }
        if(root.left==null && root.right==null && (sum+root.val)!=targetSum){
            return false;
        }
        boolean left=ps(root.left,targetSum, sum+root.val);
        boolean right=ps(root.right,targetSum,sum+root.val);
        return(left || right);
    }
}