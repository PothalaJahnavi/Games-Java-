package TicTacToeGame;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import javax.swing.border.Border;

public class TicTacToe extends JPanel {
    private int boardWidth;
    private int boardHeight;
    private int tileSize = 200;

    private JLabel textLabel;
    private JButton[][] board = new JButton[3][3];

    String playerX = "X";
    String playerO = "O";
    String currentPlayer = "X";

    boolean gameOver = false;
    int moveCount = 0;

    TicTacToe(int width, int height) {
        this.boardWidth = width;
        this.boardHeight = height;

        // panel settings
        setPreferredSize(new Dimension(boardWidth, boardHeight));
        setBackground(Color.DARK_GRAY);
        setLayout(null); // disable default layout to place label manually

        // create label
        textLabel = new JLabel("Tic Tac Toe", SwingConstants.CENTER);
        textLabel.setForeground(Color.white);
        textLabel.setFont(new Font("Times", Font.BOLD, 50));
        textLabel.setOpaque(true);
        textLabel.setBackground(Color.DARK_GRAY);

        // position label (x, y, width, height)
        textLabel.setBounds(0, 0, boardWidth, 50);

        // add label to panel
        add(textLabel);

        // create buttons
        int startY = 50; // leave space for label
        Border gridBorder = BorderFactory.createLineBorder(Color.WHITE, 2);

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                JButton tile = new JButton();
                tile.setBounds(c * tileSize, startY + r * tileSize, tileSize, tileSize);
                tile.setBackground(Color.DARK_GRAY);
                tile.setForeground(Color.WHITE);
                tile.setFont(new Font("Arial", Font.BOLD, 100));
                tile.setFocusable(false);
                tile.setOpaque(true);
                tile.setContentAreaFilled(true);
                tile.setFocusPainted(false);
                tile.setBorder(gridBorder); // 👈 gives grid lines
                tile.setMargin(new java.awt.Insets(0, 0, 0, 0));

                board[r][c] = tile;
                add(tile);

                tile.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        if (gameOver)
                            return;
                        JButton btn = (JButton) e.getSource();
                        if (btn.getText().equals("")) {
                            btn.setText(currentPlayer);
                            moveCount++;

                            if (checkWinner()) {
                                textLabel.setText(currentPlayer + " Wins! Press Enter to Restart");
                                gameOver = true;
                            } else if (moveCount == 9) {
                                textLabel.setText("Draw! Press Enter to Restart");
                                gameOver = true;
                            } else {
                                currentPlayer = currentPlayer.equals(playerX) ? playerO : playerX;
                                textLabel.setText(currentPlayer + "'s turn");
                            }
                        }
                    }
                });
            }
        }

        // Restart game on Enter
        setFocusable(true);
        requestFocusInWindow();
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (gameOver && e.getKeyCode() == KeyEvent.VK_ENTER) {
                    resetGame();
                }
            }
        });
    }

    public boolean checkWinner() {
        // horizontal
        for (int r = 0; r < 3; r++) {
            if (!board[r][0].getText().equals("") &&
                board[r][0].getText().equals(board[r][1].getText()) &&
                board[r][1].getText().equals(board[r][2].getText())) {
                setWinner(board[r][0]);
                setWinner(board[r][1]);
                setWinner(board[r][2]);
                return true;
            }
        }
    
        // vertical
        for (int c = 0; c < 3; c++) {
            if (!board[0][c].getText().equals("") &&
                board[0][c].getText().equals(board[1][c].getText()) &&
                board[1][c].getText().equals(board[2][c].getText())) {
                setWinner(board[0][c]);
                setWinner(board[1][c]);
                setWinner(board[2][c]);
                return true;
            }
        }
    
        // main diagonal
        if (!board[0][0].getText().equals("") &&
            board[0][0].getText().equals(board[1][1].getText()) &&
            board[1][1].getText().equals(board[2][2].getText())) {
            setWinner(board[0][0]);
            setWinner(board[1][1]);
            setWinner(board[2][2]);
            return true;
        }
    
        // reverse diagonal
        if (!board[0][2].getText().equals("") &&
            board[0][2].getText().equals(board[1][1].getText()) &&
            board[1][1].getText().equals(board[2][0].getText())) {
            setWinner(board[0][2]);
            setWinner(board[1][1]);
            setWinner(board[2][0]);
            return true;
        }
    
        return false;
    }
    

    public void setWinner(JButton tile) {
        tile.setForeground(Color.GREEN);
        tile.setBackground(Color.GRAY);
    }

    public void resetGame() {
        gameOver = false;
        moveCount = 0;
        currentPlayer = playerX;
        textLabel.setText("Tic Tac Toe");

        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                board[r][c].setText("");
                board[r][c].setForeground(Color.WHITE);
                board[r][c].setBackground(Color.DARK_GRAY);
            }
        }

        requestFocusInWindow();
        repaint();
    }
}
