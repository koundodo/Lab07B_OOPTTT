import javax.swing.*;
import java.awt.*;

public class TTTFrame extends JFrame
{
    private TTTTileButton[][] buttons;
    private TTTGame game;
    private JButton quitButton;

    public TTTFrame()
    {
        buttons = new TTTTileButton[3][3];
        game = new TTTGame();
        setTitle("Tic Tac Toe");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        createBoardPanel();
        createButtonPanel();
        setSize(500, 550);
        setLocationRelativeTo(null);
        setVisible(true);
    }
    private void createBoardPanel()
    {
        JPanel boardPanel = new JPanel(new GridLayout(3, 3));
        for (int row = 0; row < 3; row++)
        {
            for(int col = 0; col < 3; col++)
            {
                TTTTileButton button = new TTTTileButton(row, col);
                button.setFont(new Font("SansSerif", Font.BOLD, 60));
                button.addActionListener(e -> handleClick((TTTTileButton)e.getSource()));

                buttons[row][col] = button;
                boardPanel.add(button);
            }
        }
        add(boardPanel, BorderLayout.CENTER);
    }
    private void createButtonPanel()
    {
        JPanel buttonPanel = new JPanel();
        quitButton = new JButton("Quit");
        quitButton.setFont(new Font("SansSerif", Font.BOLD, 20));
        quitButton.addActionListener(e ->
        {
            JOptionPane.showMessageDialog(this, "Thanks for playing!");
            System.exit(0);
        });
        buttonPanel.add(quitButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }
    private void handleClick(TTTTileButton button)
    {
        String player = game.getCurrentPlayer();
        boolean legalMove = game.makeMove(button.getRow(), button.getCol());

        if (!legalMove)
        {
            JOptionPane.showMessageDialog(this, "Illegal move. This square is already filled.");
            return;
        }
        button.setText(player);
        if(game.checkWin())
        {
            JOptionPane.showMessageDialog(this, player + " wins!");
            promptPlayAgain();
            return;
        }
        if (game.checkTie())
        {
            JOptionPane.showMessageDialog(this, "The game is a tie!");
            promptPlayAgain();
            return;
        }
        game.switchPlayer();
    }
    private void promptPlayAgain()
    {
        int choice = JOptionPane.showConfirmDialog(
                this, "Do you want to play again?", "Play Again",
                JOptionPane.YES_NO_OPTION);

        if (choice == JOptionPane.YES_OPTION)
        {
            resetButtons();
            game.reset();
        }
        else
        {
            JOptionPane.showMessageDialog(this, "Thank you for playing.");
            System.exit(0);
        }
    }
    private void resetButtons()
    {
        for (int row = 0; row < 3; row++)
        {
            for (int col = 0; col < 3; col++)
            {
                buttons[row][col].setText("");
                buttons[row][col].setEnabled(true);
            }
        }
    }
}
