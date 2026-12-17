class Solution {
    public void print (int index , int [] candidates , int target , List<Integer> list , List<List<Integer>> result){
        if(index == candidates.length){
            if(target == 0)
            {
                result.add(new ArrayList<>(list)) ;

            }
            return ;
            
        }
        if(candidates[index] <= target){
            list.add(candidates[index]) ;
            print(index , candidates , target-candidates[index] , list , result) ;
            list.remove(list.size()-1) ;
        
        }
        print(index+1 , candidates , target , list , result);
    }
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> result = new ArrayList<>() ;
        print(0 , candidates , target , new ArrayList<>() , result) ;
        return result ;
    }
}