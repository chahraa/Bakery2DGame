package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.util.Timer;



public class Shoot extends Walker {
    private static final float MOVE_SPEED = 2.5f;  // Speed of the enemy's movement
    private boolean movingRight = true;
    private static final Shape s = new BoxShape(0.9f,0.5f);
    private static final BodyImage image = new BodyImage("data/cheese.png", 1.5f);// Direction of movement (right to left or left to right)

    public Shoot(World world) {
        super(world,s);// Size of the enemy
        // Add an image for the enemy (optional, you can replace with your own)
        addImage(image);
        this.setPosition(new Vec2(-10,-1));
        this.setAlwaysOutline(true);

        // Set up a timer for movement
        Timer timer = new Timer();
        timer.scheduleAtFixedRate(new java.util.TimerTask() {
            @Override
            public void run() {
                move();
            }
        }, 0, 50);  // Move every 50ms (adjust for speed)
    }

    // Move the enemy left and right
    private void move() {
        if (movingRight) {
            this.setLinearVelocity(new Vec2(MOVE_SPEED, 0));
        } else {
            this.setLinearVelocity(new Vec2(-MOVE_SPEED, 0));
        }

        // Reverse direction when the enemy reaches the boundary (you can set your own limits here)
        if (this.getPosition().x > 12) {
            movingRight = false;
        }
        if (this.getPosition().x < -12) {
            movingRight = true;
        }
    }
}
