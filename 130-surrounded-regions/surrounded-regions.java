class Solution {

    boolean valid(int i, int j, int m, int n) {
        return i >= 0 && i < m && j >= 0 && j < n;
    }

    int[] x = {-1,1,0,0};
    int[] y = {0,0,-1,1};


    public void dfs(char[][] board , int m , int n , int i , int j)
    {
        board[i][j] = '#';

        for(int  k = 0 ; k<4 ; k++){
            
            int row = i + x[k];
            int col = j + y[k];

            if(valid(row,col,m,n) && board[row][col] == 'O'){
                dfs( board,m,n,row,col);
            }
        }
        return;
    }


    public void solve(char[][] board) {

        int  m  = board.length;
        int  n = board[0].length;

        //for first row
        for(int j = 0 ; j<n ;j++){
            if( board[0][j] == 'O'){
                dfs( board,m,n,0,j);
            }
        }

        //last row
        for(int j = 0 ; j<n ;j++){
            if( board[m-1][j] == 'O'){
                dfs( board,m,n,m-1,j);
            }
        }
        
        //first column
        for(int i = 0 ; i<m ;i++){
            if( board[i][0] == 'O'){
                dfs( board,m,n,i,0);
            }
        }
        
        //last column
        for(int i = 0 ; i<m ;i++){
            if( board[i][n-1] == 'O'){
                dfs( board,m,n,i,n-1);
            }
        }

        for(int i = 0 ; i< m ; i++){
            for( int j = 0 ; j<n ; j++){
                if( board[i][j] == '#')
                {
                     board[i][j] = 'O';
                }
                else{
                     board[i][j] = 'X';
                }
            }
        }
        return;
    }
}

