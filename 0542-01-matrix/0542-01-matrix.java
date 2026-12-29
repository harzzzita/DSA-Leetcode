class Solution {
    public int[][] updateMatrix(int[][] mat) {
        Queue<int[]> q= new LinkedList<>() ;
        int n = mat.length ;
        int m = mat[0].length ;

        for(int i = 0 ;i<n ; i++){
            for(int j = 0 ; j<m ; j++){
                if(mat[i][j] == 0){
                    q.add(new int []{i, j});
                }
            }
        }
        int [] dr = {-1 , 1 ,0 ,0} ; 
        int [] dc = {0 , 0 , -1 , 1} ;

        while(!q.isEmpty()){
            int size = q.size() ;
            for(int i = 0 ; i<size ; i++){
                int [] curr = q.remove() ;
                int r = curr[0] ;
                int c = curr[1] ;

                for(int d =0 ; d<4 ; d++){
                    int nr = r +dr[d] ;
                    int nc = c+dc[d] ;

                    if(nr>=0 &&nc>=0 && nr<n && nc<m && mat[nr][nc] == 1 ){
                        mat[nr][nc]= mat[r][c]+1 ;

                        mat[nr][nc]=0 ;

                        q.add(new int []{nr , nc}) ;
                    }
                }
            }
        }
        return mat ;
    }
}