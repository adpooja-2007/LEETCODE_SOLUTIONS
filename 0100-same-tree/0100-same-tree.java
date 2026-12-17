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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        Queue<TreeNode> pp = new LinkedList<>();
        Queue<TreeNode> qq = new LinkedList<>();
        pp.offer(p);
        qq.offer(q);
        //if(pp.poll()!= qq.poll())return false;
        while(!pp.isEmpty() && !qq.isEmpty()){
            TreeNode temp1 = pp.poll();
            TreeNode temp2 = qq.poll();
            if(temp1 == null && temp2 == null){
                continue;
            }
            if(temp1 == null || temp2 == null){
                return false;
            }     
            if(temp1.val != temp2.val){
                return false;
            }
            pp.offer(temp1.left);
            pp.offer(temp1.right);
            qq.offer(temp2.left);
            qq.offer(temp2.right);

        }
    return pp.isEmpty() && qq.isEmpty();
    }
}