class Solution {
    public void print(int index , int[]candidates , int target , List<Integer>list , List<List<Integer>> result){
        if(target==0){
            result.add(new ArrayList<>(list)) ;
            return ;
        }
        for(int i = index ; i<candidates.length ; i++){
            if(i>index && candidates[i] == candidates[i-1]) continue ;
            if(candidates[i] > target) break ;
        
        list.add(candidates[i]) ;
        print(i+1 , candidates , target-candidates[i] , list ,result ) ;
        list.remove(list.size()-1) ;
        }
    }
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates) ;
        List<List<Integer>> result = new ArrayList<>() ;
        print(0 , candidates , target , new ArrayList<>() , result) ;
        return result ;
    }
}