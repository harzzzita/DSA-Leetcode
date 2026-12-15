class Solution {
    public void print(int index , int[]nums, List<Integer> list , List<List<Integer>> result ){
        if(index == nums.length){
            result.add(new ArrayList<>(list)) ;
            return ;
        }

        list.add(nums[index]) ;
        print(index+1 , nums , list , result) ;

        list.remove(list.size()-1) ;
        print(index+1 , nums , list , result ) ;
    }

    public List<List<Integer>> subsets(int[] nums) {
       List<List<Integer>> result = new ArrayList <>() ;
      print(0 , nums , new ArrayList<>() , result) ;
      return result ;
    }
}