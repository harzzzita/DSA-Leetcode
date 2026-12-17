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
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> result = new ArrayList<>() ;
        output(root , new ArrayList<>() , result , 0 , targetSum) ;
        return result ;
    }
    public void output (TreeNode root , List<Integer> list , List<List<Integer>> result , int sum , int targetSum){
        if(root == null) return ;
        sum += root.val ;
        list.add(root.val) ;

        if(root.left == null && root.right == null && sum == targetSum){
            result.add(new ArrayList<>(list)) ;
        }
        output(root.left , list, result , sum , targetSum) ;
        output(root.right , list , result ,sum , targetSum) ;

        list.remove(list.size()-1) ;
        
    }
}