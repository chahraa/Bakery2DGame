
package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.util.Timer;



/**
 * The Shoot class represents a horizontally moving flying enemy
 */
public class Shoot extends Walker {
    private static final float MOVE_SPEED = 4.5f;  // Speed of the enemy's movement
    private boolean movingRight = true;
    private static final Shape s = new BoxShape(0.6f,0.4f);
    private static final BodyImage image = new BodyImage("data/flying.png", 4.5f);// Direction of movement (right to left or left to right)

    /**
     * Constructs a Shoot enemy that automatically moves back and forth.
     *
     * @param world The game world.
     */
    public Shoot(World world) {
        super(world,s);

        addImage(image);
        this.setPosition(new Vec2(-5,5.5f));

        // Set up a timer for movement
        Timer timer = new Timer();
        timer.scheduleAtFixedRate(new java.util.TimerTask() {
            @Override
            public void run() {
                move();
            }
        }, 0, 50);  // Move every 50ms
    }

    /**
     * Updates the enemy's movement, switching direction at boundaries.
     */
    private void move() {
        if (movingRight) {
            this.setLinearVelocity(new Vec2(MOVE_SPEED, 0));
        } else {
            this.setLinearVelocity(new Vec2(-MOVE_SPEED, 0));
        }

        // Reverse direction when the enemy reaches the boundary
        if (this.getPosition().x > 10) {
            movingRight = false;
        }
        if (this.getPosition().x < -10) {
            movingRight = true;
        }
    }
}
