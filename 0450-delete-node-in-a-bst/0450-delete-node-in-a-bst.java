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
    public int minimum(TreeNode root){
        TreeNode temp = root;
        if(temp.left==null){ //if left is null...then the temp value is minimum
            return temp.val;
        }
        return minimum(root.left); 
    }
    public TreeNode deleteNode(TreeNode root, int key) {
        if(root == null){ // for already empty root cant insert
            return null;
        }
        if(key< root.val){
            root.left = deleteNode(root.left,key); // for the left side deletion search
        }
        else if(key > root.val){
            root.right = deleteNode(root.right,key); //for right side
        }
        else{ // reached the deletion point
        // only for one child
            if(root.left == null){ // when left child is absent
                return root.right;
            }
            else if(root.right == null){// when the right child is absent 
                return root.left;
            }
            else{
                int min = minimum(root.right);
                root.val = min; // finding the minimum value
                root.right = deleteNode(root.right, min);
            }
        }
        return root;
    }
}