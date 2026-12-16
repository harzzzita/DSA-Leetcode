class Solution {
    public void print (int index , int [] nums , List<Integer>list , List<List<Integer>> ans){
        if(index == nums.length){
            ans.add(new ArrayList<>(list)) ;
            return ;
        }
        list.add(nums[index]) ;
        print(index+1 , nums , list , ans) ;

        list.remove(list.size()-1) ;
        print(index+1 , nums , list , ans) ;

    }
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> ans = new ArrayList<>() ;
        print(0 , nums , new ArrayList<>() , ans) ;
        return ans ;
    }
}