package game;
import javax.swing.*;

public class Game {
    public Game(){
        GameWorld w = new GameWorld();

        View view = new View(w,500,500);

        final JFrame frame = new JFrame("Fight For Coffee");
        frame.add(view);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationByPlatform(true);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);

        w.start();

    }
    public static void main(String[] args) {

        new Game();

    }
}
