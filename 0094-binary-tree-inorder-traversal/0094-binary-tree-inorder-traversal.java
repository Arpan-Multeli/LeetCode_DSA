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
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> lis = new ArrayList<>();
        if(root == null )
        return lis;

        lis.addAll(inorderTraversal(root.left));
        lis.add(root.val);
        lis.addAll(inorderTraversal(root.right)); 

        return lis;
    }
}