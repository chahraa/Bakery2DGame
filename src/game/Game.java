package game;
import javax.swing.*;

public class Game {
    public Game(){
        GameWorld w = new GameWorld();

        CollisionsControl collisionsControl = w.getCollisionsControl();

        View view = new View(w,500,500,collisionsControl);

        BakerController controller = new BakerController(w.getBaker());
        view.addKeyListener(controller);

        EnemyController c2 = new EnemyController(w.getEnemy(),-8,-3);


        view.addMouseListener(new GiveFocus(view));




        final JFrame frame = new JFrame("Create A New Baked Good");
        frame.add(view);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationByPlatform(true);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);

        w.start();

    }
}
