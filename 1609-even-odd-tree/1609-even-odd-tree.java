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
    public boolean isEvenOddTree(TreeNode root) {
        Queue <TreeNode> q = new LinkedList<>() ;
        int level = 0 ;
        if(root == null) return true ;
        q.add(root) ;
        while(!q.isEmpty()){
            int size = q.size() ;

            for(int i = 1 ; i<=size ; i++){
                TreeNode curr = q.remove() ;
                if(level%2==0) {
                    if(curr.val%2 ==0 || (i<size && curr.val>=q.peek().val)) {
                        return false;
                    }
            } else{
                if(curr.val%2 != 0 || (i<size && curr.val <= q.peek().val)){
                    return false ;
                }
            }
            if(curr.left != null) q.add(curr.left) ;
            if(curr.right != null) q.add(curr.right) ;
        }
        level++;
        }
        return true ;
    }
} 