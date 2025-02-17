package game;
import city.cs.engine.UserView;

import javax.swing.*;
import java.awt.*;

public class View extends UserView {
    private Image background;
    public View(GameWorld world, int width, int height) {
        super(world, width, height);
        background = new ImageIcon("data/back.jpg").getImage();
    }

    @Override
    protected void paintBackground(Graphics2D g) {
        g.drawImage(background, -4, 0, getWidth(), getHeight(), this);
    }
}