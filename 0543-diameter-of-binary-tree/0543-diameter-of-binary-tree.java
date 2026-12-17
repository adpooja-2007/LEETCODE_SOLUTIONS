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
    int dia = 0; // initialise this as global
    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return dia;
    }
    public int height(TreeNode root){
        if(root == null){
            return 0;
        }
        int lt = height(root.left);
        int rt = height(root.right);
        dia = Math.max(dia, lt+rt); // for comparing the dia and sum of right and left
        return 1+Math.max(lt, rt); //for inner height calculation
    }
}