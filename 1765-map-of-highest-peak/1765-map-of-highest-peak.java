class Solution {
    public int[][] highestPeak(int[][] isWater) {
        int n = isWater.length ;
        int m = isWater[0].length ;
        int[][] result = new int[n][m] ;

        Queue<int[]>q = new LinkedList<>() ;

        for(int i = 0 ; i<n ; i++){
            for(int j = 0; j<m ; j++){
               if(isWater[i][j] == 1){
                q.add(new int[]{i, j}) ;
               }
            }
        }
        int[] dr = {-1 , 1 , 0 , 0} ;
        int[] dc = {0 , 0 , -1 , 1} ;

        while(!q.isEmpty()){
            int size = q.size() ;

            for(int i = 0 ; i<size ; i++){
                int[]curr = q.remove() ;
                int r = curr[0] ;
                int c = curr[1] ;
                
                for(int d = 0 ; d<4 ; d++){
                    int nr = r+dr[d] ;
                    int nc = c+dc[d] ;

                    if(nr>=0 && nc>=0 && nr<n && nc<m && isWater[nr][nc] == 0){
                        result[nr][nc] = result[r][c]+1 ;

                        isWater[nr][nc] = 1 ;
                        q.add(new int []{nr , nc}) ;
                    }
                }

            }
        }
        return result ;
    }
}