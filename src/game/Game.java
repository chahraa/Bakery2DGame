package game;
import org.jbox2d.common.Vec2;

import javax.swing.*;

public class Game {
    public Game(){
        GameWorld w = new GameWorld();


        Baker b1 = new Baker(w);
        b1.getbaker().setPosition(new Vec2(-8,4));


        View view = new View(w,500,500);

        Enemies en1 = new Enemies(w);
        en1.setPosition(new Vec2(8,3.5f));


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
