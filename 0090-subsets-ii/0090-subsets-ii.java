class Solution {
    public void print(int index , int[]nums, List<Integer> list , List<List<Integer>> result ){
        if(index == nums.length){
            result.add(new ArrayList<>(list)) ;
            return ;
        }

        list.add(nums[index]) ;
        print(index+1 , nums , list , result) ;

        list.remove(list.size()-1) ;
        while(index < nums.length-1 && nums[index] == nums[index+1]) {
            index++;
        }
        print(index+1 , nums , list , result ) ;
    }

    public List<List<Integer>> subsetsWithDup(int[] nums) {
        Arrays.sort(nums) ;
        List<List<Integer>> result = new ArrayList <>() ;
        print(0 , nums, new ArrayList<>() , result ) ;
        return result ;
    }
}