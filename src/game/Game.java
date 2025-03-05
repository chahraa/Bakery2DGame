package game;
import city.cs.engine.BodyImage;
import city.cs.engine.BoxShape;
import city.cs.engine.PolygonShape;
import city.cs.engine.Shape;
import org.jbox2d.common.Vec2;

import javax.swing.*;

public class Game {
    public Game(){
        GameWorld w = new GameWorld();

        View view = new View(w,500,500);

        BakerController controller = new BakerController(w.getBaker());
        view.addKeyListener(controller);

        EnemyController c2 = new EnemyController(w.getEnemy(),-12,-3);

        view.addMouseListener(new GiveFocus(view));


        final JFrame frame = new JFrame("Fight For Coffee");
        frame.add(view);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationByPlatform(true);
        frame.setResizable(false);
        frame.pack();
        frame.setVisible(true);

        w.start();

    }
}
