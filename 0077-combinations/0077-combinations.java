class Solution {
    public void combination (int index , int n , int k , List<Integer> list , List<List<Integer>> result){
        if(k == 0 ){
            result.add(new ArrayList<>(list)) ;
            return ;
        }
        for(int i = index ; i<=n ; i++){
            if(i > n || k <= 0 ) break ;
            list.add(i) ;
            combination(i+1 , n , k-1 , list , result) ;
            list.remove(list.size()-1) ;
        }
    }
    public List<List<Integer>> combine(int n, int k) {
        List<List<Integer>> result = new ArrayList<>() ;
        combination(1 ,n , k , new ArrayList<>() , result) ;
        return result ;
    }
}