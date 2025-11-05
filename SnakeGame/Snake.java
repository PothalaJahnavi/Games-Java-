import javax.swing.*;
import javax.swing.Timer;

import java.awt.*;
import java.awt.event.*;
import java.util.*;

// we are extending JPanel to create our play area
public class Snake extends JPanel implements ActionListener, KeyListener {

    private class Tile {
        int x;
        int y;

        Tile(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    private int boardHeight;
    private int boardWidth;
    private int tileSize = 25; // each tile 25x25 pixels

    Tile snakeHead;
    Tile food;

    Random random;

    Timer gameLoop;

    int velocityX;
    int velocityY;

    ArrayList<Tile> snakeBody;

    boolean gameOver = false;

    Snake(int width, int height) {
        this.boardHeight = height;
        this.boardWidth = width;

        // set the panel size
        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));

        // color the background
        setBackground(Color.black);

        // listen for key presses
        addKeyListener(this);
        setFocusable(true);

        // initialize snake head position
        snakeHead = new Tile(5, 5);
        food = new Tile(10, 10);

        snakeBody = new ArrayList<Tile>();

        random = new Random();
        placeFood();

        // for movement of snake left or right or top or bottom
        velocityX = 0;
        velocityY = 1;

        gameLoop = new Timer(100, this);
        gameLoop.start();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        // draw grid
        // g.setColor(Color.darkGray);
        // for (int i = 0; i < boardWidth / tileSize; i++) {
        // // x1,y1,x2,y2 horizontal line
        // g.drawLine(0, i * tileSize, boardWidth, i * tileSize);
        // // x1,y1,x2,y2 vertical line
        // g.drawLine(i * tileSize, 0, i * tileSize, boardHeight);
        // }
        // draw the snake
        g.setColor(Color.green);
        g.fill3DRect(snakeHead.x * tileSize, snakeHead.y * tileSize, tileSize, tileSize, true);

        // draw snake body
        for (int i = 0; i < snakeBody.size(); i++) {
            Tile snakePart = snakeBody.get(i);
            g.fill3DRect(snakePart.x * tileSize, snakePart.y * tileSize, tileSize, tileSize, true);

            // move along with head
        }

        // food
        g.setColor(Color.red);
        g.fill3DRect(food.x * tileSize, food.y * tileSize, tileSize, tileSize, true);

        // draw score
        g.setFont(new Font("Times", Font.PLAIN, 16));
        if (gameOver) {
            g.setColor(Color.red);
            g.drawString("Game Over! Score: " + snakeBody.size(), tileSize - 16, tileSize);
            g.drawString("Press ENTER to Restart", tileSize - 16, tileSize * 2);
        } else {
            g.setColor(Color.green);
            g.drawString("Score: " + String.valueOf(snakeBody.size()), tileSize - 16, tileSize);
        }
    }

    public void placeFood() {
        food.x = random.nextInt(boardWidth / tileSize); // we get in a range of 0-24
        food.y = random.nextInt(boardHeight / tileSize); // we get in a range of 0-24
    }

    public void move() {
        if (collision(snakeHead, food)) {
            snakeBody.add(new Tile(food.x, food.y));
            placeFood();
        }

        // snake body
        for (int i = snakeBody.size() - 1; i >= 0; i--) {
            Tile snakePart = snakeBody.get(i);
            if (i == 0) {
                snakePart.x = snakeHead.x;
                snakePart.y = snakeHead.y;
            } else {
                Tile prevSnakePart = snakeBody.get(i - 1);
                snakePart.x = prevSnakePart.x;
                snakePart.y = prevSnakePart.y;
            }
        }
        // snake head
        snakeHead.x += velocityX;
        snakeHead.y += velocityY;

        // game over conditions
        // if snake head and snake body collids
        for (int i = 0; i < snakeBody.size(); i++) {
            if (collision(snakeHead, snakeBody.get(i)))
                this.gameOver = true;
        }
        // go out of border
        if (snakeHead.x * tileSize < 0 ||
                snakeHead.x * tileSize > boardWidth ||
                snakeHead.y * tileSize < 0 ||
                snakeHead.y * tileSize > boardHeight) {
            this.gameOver = true;
        }

    }

    public boolean collision(Tile t1, Tile t2) {
        return t1.x == t2.x && t1.y == t2.y;
    }

    public void restartGame() {
        snakeHead = new Tile(5, 5);
        snakeBody.clear();
        velocityX = 0;
        velocityY = 1;
        placeFood();
        gameOver = false;
        gameLoop.start();
        repaint();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
        if (gameOver)
            gameLoop.stop();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (gameOver) {
            if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                restartGame();
            }
            return; // don't allow movement while game over
        }

        if (e.getKeyCode() == KeyEvent.VK_UP && velocityY != 1) {
            velocityX = 0;
            velocityY = -1;
        } else if (e.getKeyCode() == KeyEvent.VK_DOWN && velocityY != -1) {
            velocityX = 0;
            velocityY = 1;
        } else if (e.getKeyCode() == KeyEvent.VK_LEFT && velocityX != 1) {
            velocityX = -1;
            velocityY = 0;
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT && velocityX != -1) {
            velocityX = 1;
            velocityY = 0;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}
