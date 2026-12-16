class Solution {

    static class Pair{
        int dis;
        int[] node;

        public Pair(int dis, int[] node){
            this.dis = dis;
            this.node = node;
        }
    }

    public boolean valid(int r,int c , int m , int n){
        return r>=0 && r<m && c>=0 && c<n;
    }

   

    public int minimumEffortPath(int[][] heights) {
         
        int m = heights.length;
        int  n = heights[0].length;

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
                return Integer.compare(a.dis, b.dis); 
            }
        );

        int[] x = {-1,1,0,0};
        int[] y = {0,0,1,-1};

        res[0][0] = 0;
        pq.offer(new Pair(0,new int[]{0,0})) ;



        while(!pq.isEmpty()){

            Pair p = pq.poll();
           
            int[] node = p.node;

            int dis = p.dis;
            int row = node[0];
            int col = node[1];

            //old value
            if(dis > res[row][col]){
                continue;
            }
            if(row == m-1 && col == n-1) {
                return dis;
}

            for(int k=0 ; k<4;k++){
                int r = row + x[k];
                int c = col + y[k];

                if(!valid(r,c,m,n)){
                    continue;
                }
                int absdiff = Math.abs(heights[row][col] - heights[r][c]);
                int newwt = Math.max(absdiff,dis);
                //relaxation
                if(newwt < res[r][c]){
                    res[r][c] = newwt;
                    pq.offer(new Pair(newwt,new int[]{r,c}));
                }
            }
        }
    return res[m-1][n-1];
    }
}