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
        List<List<Integer>> output = new ArrayList<>();
        List<Integer> currPath = new ArrayList<>();
        solve(root, 0, targetSum , currPath, output);
        return output;
        
    }
    public void solve (TreeNode root , int currSum , int targetSum ,List<Integer> currPath , List<List<Integer>> output){
        if(root == null) return ;
        currSum += root.val ;
        currPath.add(root.val) ;

        if(root.left == null && root.right == null && currSum == targetSum){
           output.add(new ArrayList<>(currPath)) ;
        }

        solve(root.left , currSum , targetSum , currPath , output) ;
        solve(root.right , currSum , targetSum , currPath , output) ;

        currPath.remove(currPath.size()-1) ;
    }
}