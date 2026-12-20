class Solution {
    public boolean valid(int r,int c , int m , int n){
        return r>=0 && r<m && c>=0 && c<n;
    }

   static class Pair{
        
        int level;
        int[] node;

        public Pair(int level, int[] node){
            this.level = level;
            this.node = node;
        }
    }


    public int swimInWater(int[][] grid) {

     
        int m =  grid.length;
        int  n =  grid[0].length;

        int[][] res = new int[m][n];

        for(int i = 0; i < m; i++) {
            for(int j = 0; j < n; j++) {
                res[i][j] = Integer.MAX_VALUE;
        }
}
        //pair of int[] {m,n}  -> m is row 
                        //        n is col
                        //{m,n}  denotes a pair

        PriorityQueue<Pair> pq = new PriorityQueue<>(
            (a, b) -> {
                return Integer.compare(a.level, b.level); 
            }
        );

        int[] x = {-1,1,0,0};
        int[] y = {0,0,1,-1};

        res[0][0] = grid[0][0];
        pq.offer(new Pair(grid[0][0],new int[]{0,0})) ;



        while(!pq.isEmpty()){

            Pair p = pq.poll();
           
            int[] node = p.node;

            int level = p.level;
            int row = node[0];
            int col = node[1];

            //old value
            if(level > res[row][col]){
                continue;
            }
            if(row == m-1 && col == n-1) {
                return level;
}

            for(int k=0 ; k<4;k++){
                int r = row + x[k];
                int c = col + y[k];

                if(!valid(r,c,m,n)){
                    continue;
                }
                int newlevel = Math.max(level, grid[r][c]);
               
            
                //relaxation
                if(newlevel < res[r][c]){
                    res[r][c] = newlevel;
                    pq.offer(new Pair(newlevel,new int[]{r,c}));
                }
            }
        }
    return res[m-1][n-1];
    }
}
