public class TTTGame
{
    private TTTBoard board;
    private String currentPlayer;
    private int moveCount;

    public TTTGame()
    {
        board = new TTTBoard();
        currentPlayer = "X";
        moveCount = 0;
    }
    public boolean makeMove(int row, int col)
    {
        if(!board.isEmpty(row, col))
        {
            return false;
        }
        board.placeMark(row, col, currentPlayer);
        moveCount++;

        return true;
    }
    public String getCurrentPlayer()
    {
        return currentPlayer;
    }
    public int getMoveCount()
    {
        return moveCount;
    }
    public boolean checkWin()
    {
        if(moveCount >= 5)
        {
            return board.checkWin();
        }
        return false;
    }
    public boolean checkTie()
    {
        if (moveCount >= 7)
        {
            return board.checkTie();
        }
        return false;
    }
    public void switchPlayer()
    {
        if(currentPlayer.equals("X"))
        {
            currentPlayer = "O";
        }
        else
        {
            currentPlayer = "X";
        }
    }
    public void reset()
    {
        board.reset();
        currentPlayer = "X";
        moveCount = 0;

    }
}
