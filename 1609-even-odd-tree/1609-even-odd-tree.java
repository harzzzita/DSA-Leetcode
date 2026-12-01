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
            List <Integer> list = new ArrayList <>() ;

            for(int i = 0 ; i<size ; i++){
                TreeNode curr = q.remove() ;
               list.add(curr.val) ;
                if(curr.left != null) q.add(curr.left) ;
                if(curr.right !=null) q.add(curr.right) ;
            }
            for(int i = 0 ; i<list.size() ; i++){
                if(level%2 == 0){
                    if( ( i>0 && list.get(i) <= list.get(i-1)) || list.get(i)%2 == 0 ) return false ;
                } else{
                    if( list.get(i)%2 != 0 || ( i>0 && list.get(i) >= list.get(i-1) )) return false ;

                }
            }
            level++;
        }
        return true ;
    }
} 