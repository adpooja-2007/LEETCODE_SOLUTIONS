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
    public boolean isBalanced(TreeNode root) {
        int val = calculate(root);
        if(val == -1)return false;
        return true;
    }
    public int calculate(TreeNode root){
        if(root == null){
            return 0;
        }
        int lt = calculate(root.left);
        int rt = calculate(root.right);
        if(lt ==-1 || rt == -1){
            return -1;
        }
        if( Math.abs(lt-rt)>1){
            return -1;
        }
        return 1+Math.max(lt,rt);
    }
}