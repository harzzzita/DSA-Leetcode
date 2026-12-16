class Solution {
    public void print(int start, int n , int k , List<Integer> list , List<List<Integer>> result){
        if(k == 0 && n == 0) {
            result.add(new ArrayList<>(list)) ;
            return ;
        }
        for(int i = start ; i<10 ; i++){
            if (i > n || k <= 0) break; 
            list.add(i) ;
            print(i+1 , n-i , k-1 , list , result) ;
            list.remove(list.size()-1) ;
          
        }

    }
    public List<List<Integer>> combinationSum3(int k, int n) {
        List<List<Integer>> result = new ArrayList<>() ;
        print(1 , n , k , new ArrayList<>() , result) ;
        return result ;
    }
}