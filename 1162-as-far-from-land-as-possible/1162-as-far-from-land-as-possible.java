class Solution {
    public int maxDistance(int[][] grid) {
        int n = grid.length ;
        int m = grid[0].length ; 

        int land = 0 ;

        Queue<int[]> q = new LinkedList<>() ;
        for(int i = 0 ; i<n ; i++){
            for(int j = 0 ; j<m; j++){
                if(grid[i][j] == 1){
                    land++;
                    q.add(new int []{i , j}) ;
                }
            }
        }

        if(land == 0 || land == n*m) return -1 ; 
        
        int[] dr = {-1 , 1 , 0 ,0} ;
        int[] dc = {0 , 0 , -1 , 1} ;

        int maxD = -1 ;

        while(!q.isEmpty()){
            int size = q.size() ;
            maxD++;
            for(int i = 0 ; i<size ; i++){
                int [] curr = q.remove() ;
                int r = curr[0] ;
                int c = curr[1] ;

                for(int d = 0 ; d<4 ; d++){
                    int nr = r+dr[d] ;
                    int nc = c+dc[d] ;

                    if(nr>=0 && nc>=0 && nr<n && nc<m && grid[nr][nc] == 0){
                      
                       grid[nr][nc] = 1 ;

                        q.add(new int []{nr , nc}) ;
                    }
                }
            }
          
        }
        return maxD ;
    }
}