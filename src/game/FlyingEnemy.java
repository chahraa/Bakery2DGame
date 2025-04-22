package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.swing.*;

public class FlyingEnemy extends Walker {
    private static final Shape shape = new BoxShape(1f, 0.6f);
    private static final BodyImage image = new BodyImage("data/enemy2.png", 2f);
    private float time = 0;

    public FlyingEnemy(World world, float x, float y) {
        super(world, shape);
        addImage(image);

        try {
            setPosition(new Vec2(x, y));
        } catch (Exception e) {
            System.err.println("[FlyingEnemy] Positioning failed: " + e.getMessage());
        }

        new Timer(50, e -> {
            try {
                flyPattern();
            } catch (Exception ex) {
                System.err.println("[FlyingEnemy] flyPattern crash: " + ex.getMessage());
            }
        }).start();
    }

    private void flyPattern() {
        if (getWorld() == null) return;

        time += 0.1f;
        float offsetY = (float)Math.sin(time) * 0.3f;
        Vec2 currentPosition = this.getPosition();
        setPosition(new Vec2(currentPosition.x, currentPosition.y + offsetY));
    }
}