
package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.swing.*;

/**
 * The FlyingEnemy class represents an enemy that floats up and down using a smooth flying pattern.
 */
public class FlyingEnemy extends Walker {
    private static final Shape shape = new CircleShape(0.9f);
    private static final BodyImage image = new BodyImage("data/mushroom.png", 2.5f);
    private float time = 0;


    /**
     * Constructs a new FlyingEnemy at a specified position.
     *
     * @param world The game world where the flying enemy exists.
     * @param x Initial x-position.
     * @param y Initial y-position.
     */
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

    /**
     * Updates the flying enemy's movement
     */
    private void flyPattern() {
        if (getWorld() == null) return;

        time += 0.1f;
        float verticalSpeed = (float)Math.sin(time) * 6f; // smoother, sinusoidal velocity
        this.setLinearVelocity(new Vec2(0, verticalSpeed));
    }

}