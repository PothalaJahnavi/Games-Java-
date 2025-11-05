package TicTacToeGame;

import javax.swing.*;

public class Main {
    public static void main(String[] args) throws Exception {
        int boardHeight = 650;
        int boardWidth = 600;

        JFrame frame = new JFrame("Tic Tac Toe");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);

        TicTacToe ticTacToe = new TicTacToe(boardWidth, boardHeight);
        frame.add(ticTacToe);
        frame.pack();
        frame.setVisible(true);

        ticTacToe.requestFocus();
    }
}
