package game;
import javax.swing.*;

// This is the Game class where all important objects of the world are created
public class Game {
    public Game(){
        // world created
        Level1 w = new Level1(this);
        // add collision control to the world
        CollisionsControl collisionsControl = w.getCollisionsControl();
        // add a view to the world
        View view = new View(w,800,600,collisionsControl);
        // add a controller object of baker
        BakerController controller = new BakerController(w.getBaker());
        view.addKeyListener(controller);
        // add a controller for mad carrot
        EnemyController c2 = new EnemyController(w.getEnemy(),-8,-3);
        // add a way to listen to keyboard
        view.addMouseListener(new GiveFocus(view));
        // add frame for the view
        final JFrame frame = new JFrame("Fight For A Baked Good");
        frame.add(view);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationByPlatform(true);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);
        // start the world
        w.start();
    }

    public void nextl(){

    }
}
