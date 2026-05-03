public class TTTBoard
{
    private String[][] board;
    public TTTBoard()
    {
        board = new String[3][3];
        reset();
    }
    public boolean isEmpty(int row, int col)
    {
        return board[row][col].equals("");
    }
    public void placeMark(int row, int col, String mark)
    {
        board[row][col] = mark;
    }
    public boolean checkWin()
    {
        for (int row = 0; row < 3; row++)
        {
            if (!board[row][0].equals("") &&
                board[row][0].equals(board[row][1]) &&
                board[row][1].equals(board[row][2]))
            {
                return true;
            }
        }
        for (int col = 0; col < 3; col++)
        {
            if (!board[0][col].equals("") &&
                    board[0][col].equals(board[1][col]) &&
                    board[1][col].equals(board[2][col]))
            {
                return true;
            }
        }
        if(!board[0][0].equals("") &&
        board[0][0].equals(board[1][1]) &&
        board[1][1].equals(board[2][2]))
        {
            return true;
        }
        if (!board[0][2].equals("") &&
            board[0][2].equals(board[1][1]) &&
            board[1][1].equals(board[2][0]))
        {
            return true;
        }
        return false;
    }
    public boolean checkTie()
    {
        if(checkWin())
        {
            return false;
        }
        for(int row = 0; row < 3; row++)
        {
            for(int col =0; col < 3; col++)
            {
                if(board[row][col].equals(""))
                {
                    return false;
                }
            }
        }
        return true;
    }
    public void reset()
    {
        for (int row = 0; row < 3; row++)
        {
            for (int col = 0; col < 3; col++)
            {
                board[row][col] = "";
            }
        }
    }

}
