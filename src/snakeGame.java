import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;
import javax.swing.*;



public class snakeGame extends JPanel implements ActionListener, KeyListener {

    private class Tile{
        int x;
        int y;

        Tile(int x, int y){
            this.x = x;
            this.y = y;
        }

    }
    int boardWidth;
    int boardHeight;
    int tileSize = 25;

    // snake
    Tile snakeHead;
    ArrayList<Tile> snakeBody;

    //food placement
    Tile food;
    Random random;

    //gameloop
    Timer gameLoop;
    int velocity_x = 0;
    int velocity_y = 1;
    boolean gameOver = false;
    boolean directionChanged = false;


    snakeGame(int boardWidth, int boardHeight) {
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
        setBackground(Color.black);
        addKeyListener(this);
        setFocusable(true);


        snakeHead = new Tile(5,5);
        snakeBody = new ArrayList<Tile>();

        food = new Tile(10,10);
        random = new Random();
        placeFood();

        gameLoop = new Timer(100, this);
        gameLoop.start();

    }

    public void paintComponent(Graphics g){
        super.paintComponent(g);
        draw(g);
    }
    public void draw(Graphics g){
        //grid
    //        g.setColor(Color.gray);
    //        for (int i = 0; i < boardWidth/tileSize; i++) {
    //            g.drawLine(i*tileSize,0,i*tileSize,boardHeight);
    //            g.drawLine(0, i*tileSize, boardWidth, i*tileSize);
    //        }

        //food
        g.setColor(Color.RED);
//        g.fillRect(food.x*tileSize, food.y *tileSize, tileSize, tileSize);
        g.fill3DRect(food.x*tileSize, food.y *tileSize, tileSize, tileSize, true);

        //Snake head
        g.setColor(Color.green);
//        g.fillRect(snakeHead.x*tileSize, snakeHead.y*tileSize ,tileSize,tileSize);
        g.fill3DRect(snakeHead.x*tileSize, snakeHead.y*tileSize ,tileSize,tileSize, true);

        //Snake body
        for (int i = 0; i < snakeBody.size(); i++) {
            Tile snakePart = snakeBody.get(i);
//            g.fillRect(snakePart.x * tileSize, snakePart.y * tileSize , tileSize, tileSize);
            g.fill3DRect(snakePart.x * tileSize, snakePart.y * tileSize , tileSize, tileSize, true);
        }

        //Score
        g.setFont(new Font("Arial", Font.BOLD, 16));
        if(gameOver){
            g.setColor(Color.red);
            g.drawString("Game Over, Score: " + String.valueOf(snakeBody.size() + " Press space to restart"),tileSize - 16, tileSize );
        }
        else {
            g.drawString("Score: " + String.valueOf(snakeBody.size()), tileSize - 16, tileSize);
        }


    }

    public void placeFood(){
        food.x = random.nextInt(boardWidth/tileSize);
        food.y = random.nextInt(boardHeight/tileSize);
    }

    public boolean collsion(Tile tile1, Tile tile2){
        return (tile1.x == tile2.x && tile1.y == tile2.y);
    }

    public void move(){
        //collision check
        if(collsion(snakeHead, food)){
            snakeBody.add(new Tile(food.x,food.y));
            placeFood();
        }

        //move the snakeBody
        for (int i = snakeBody.size()-1; i >= 0; i--) {
            Tile snakePart = snakeBody.get(i);
            if(i == 0){
                snakePart.x = snakeHead.x;
                snakePart.y = snakeHead.y;
            }
            else {
                Tile prevSnakePart = snakeBody.get(i-1);
                snakePart.x = prevSnakePart.x;
                snakePart.y = prevSnakePart.y;
            }
        }

       //snakehead direction
       snakeHead.x += velocity_x;
       snakeHead.y += velocity_y;

       //gameOver Conditions
        for (int i = 0; i < snakeBody.size(); i++) {
            if(collsion(snakeHead,snakeBody.get(i))){
                gameOver = true;
            }
        }

        if (snakeHead.x*tileSize < 0 || snakeHead.x*tileSize>boardWidth || snakeHead.y*tileSize < 0 || snakeHead.y*tileSize > boardHeight){
            gameOver = true;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        move();
        repaint();
        directionChanged = false;
        if (gameOver){
            gameLoop.stop();
        }

    }

    @Override
    public void keyPressed(KeyEvent e) {

        if (directionChanged){
            return;
        }

        if(e.getKeyCode() == KeyEvent.VK_UP && velocity_y != 1){
            velocity_x=0;
            velocity_y=-1;
            directionChanged = true;
        }
        else if(e.getKeyCode() == KeyEvent.VK_DOWN && velocity_y != -1){
            velocity_x=0;
            velocity_y=1;
            directionChanged = true;
        }
        else if(e.getKeyCode() == KeyEvent.VK_LEFT && velocity_x != 1){
            velocity_x=-1;
            velocity_y=0;
            directionChanged = true;
        }
        else if(e.getKeyCode() == KeyEvent.VK_RIGHT && velocity_x != -1){
            velocity_x=1;
            velocity_y=0;
            directionChanged = true;
        }
        else if(e.getKeyCode() == KeyEvent.VK_SPACE && gameOver){
            resetGame();

        }
    }

    private void resetGame() {
        snakeHead = new Tile(5, 5);
        snakeBody.clear();

        velocity_x = 0;
        velocity_y = 1;

        gameOver = false;

        placeFood();

        gameLoop.start();
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyReleased(KeyEvent e) {}

}
