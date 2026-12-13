class Solution {
    public boolean isValidSudoku(char[][] board) {
        for(int i=0;i<9;i++){
            for(int j=0;j<9;j++){
                if(board[i][j]=='.') continue;
                 char num=board[i][j];
                 board[i][j]='.';
                if(isValid(i,j,board,num)==false) return false;
                board[i][j]=num;

            }
        }
    return true;
    }
    public boolean isValid(int r,int c,char[][]board,int num){
        //row check
        for(int i=0;i<9;i++){
            if(board[i][c]==num) return false;
        }
        //column check
        for(int i=0;i<9;i++){
            if(board[r][i]==num) return false;
        }
        //3*3 matrix check
        int sRow=(r/3)*3;
        int sCol=(c/3)*3;
        for(int i=sRow;i<sRow+3;i++){
            for(int j=sCol;j<sCol+3;j++){
                if(board[i][j]==num) return false;
            }
        }
        return true;
    }
}