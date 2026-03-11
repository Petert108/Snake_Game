import javax.swing.*;

public class App {

    public static void main(String[] args) throws Exception{
        int boardWidth = 600;
        int boardHeight = 600;
        int tileSize = 25;

        JFrame frame = new JFrame("Snake");
        frame.setSize(boardWidth, boardHeight);
        frame.setResizable(false);
        frame.setLocationRelativeTo(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        snakeGame snakeGame = new snakeGame(boardWidth,boardHeight);
        frame.add(snakeGame);
        frame.pack();
        snakeGame.requestFocus();





        // set visible, always last
        frame.setVisible(true);
    }
}
