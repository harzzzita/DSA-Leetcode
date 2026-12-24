class Solution {
    public int orangesRotting(int[][] grid) {
        int n = grid.length ;
        int m = grid[0].length ;

            Queue<int[]> q = new LinkedList<>() ;
            int fresh = 0;

            for(int i = 0 ; i<n ;i++){
                for(int j = 0 ; j<m ;j++){
                    if(grid[i][j] == 2){
                        q.add(new int []{i , j}) ;
                    } else if(grid[i][j] == 1){
                        fresh++ ;
                    }
                }
            } 
            int time = 0 ;
            int[]dr = {-1, 1 , 0 ,0} ;
            int[]dc ={0,0,-1,1} ;

            while(!q.isEmpty() && fresh>0){
                int size = q.size() ;
                
                for(int i = 0 ; i<size ; i++){
                    int[] curr = q.remove() ;
                    int r = curr[0] ;
                    int c = curr[1] ;


                    for(int d = 0 ; d<4 ; d++){
                        int nr = r+dr[d] ;
                        int nc = c+dc[d] ;

                        if(nr>=0 && nc>=0 && nr<n && nc<m && grid[nr][nc] == 1){
                            grid[nr][nc] = 2 ;
                            fresh--;

                            q.add(new int []{nr, nc}) ;
                        }
                    }
                }
                time++;
    }
    return fresh==0 ? time:-1 ;
    }
}