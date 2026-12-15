class Solution:
    def isValidSudoku(self, board: list[list[str]]) -> bool:
        row_Set=[set()for _ in range(9)]
        col_Set=[set() for _ in range(9)]
        grid_Set=[set() for _ in range(9)]
        for i in range(9):
            for j in range(9):
                if(board[i][j]=='.'):
                    continue
                grid_No=(i//3)*3+(j//3)
                isPresentInRow=board[i][j] in row_Set[i]
                isPresentInCol=board[i][j] in col_Set[j]
                isPresentInGrid=board[i][j] in grid_Set[grid_No]
                if isPresentInRow or isPresentInCol or isPresentInGrid :
                    return False
                row_Set[i].add(board[i][j])
                col_Set[j].add(board[i][j])
                grid_Set[grid_No].add(board[i][j])
        return True