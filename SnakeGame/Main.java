
import javax.swing.*;

public class Main{
    public static void main(String[] args) throws Exception{
        System.out.println("Snake Game Started");
        int boardWidth=600;
        int boardHeight=600;

        JFrame frame=new JFrame("Snake Game");
        frame.setVisible(true);
        frame.setSize(boardWidth,boardHeight);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);     // the frame appears in the center of page  
        frame.setResizable(false);     //we need a fixed size 

        // create the game area by extending JPanel
        Snake snakeGame=new Snake(boardWidth,boardHeight);
        frame.add(snakeGame);
        // here we have 600 for the frame and same 600 for the game area ...but title takes some space .. so to exclude that we pack the panel 
        frame.pack(); 

        snakeGame.requestFocus();
    }
}