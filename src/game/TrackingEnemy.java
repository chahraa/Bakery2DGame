
package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import java.util.Timer;
import java.util.TimerTask;

/**
 * The TrackingEnemy class represents an enemy that follows and chases the player (baker) horizontally.
 */
public class TrackingEnemy extends Walker {
    private static final Shape shape = new BoxShape(1f, 0.6f);
    private static final BodyImage image = new BodyImage("data/cheese.png", 2f);
    private final Baker target;

    /**
     * Constructs a TrackingEnemy targeting the player baker.
     *
     * @param world The game world.
     * @param bakerTarget The player character to follow.
     * @param x Initial x-coordinate.
     * @param y Initial y-coordinate.
     */
    public TrackingEnemy(World world, Baker bakerTarget, float x, float y) {
        super(world, shape);
        addImage(image);
        setPosition(new Vec2(x, y));
        this.target = bakerTarget;

        Timer timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                track();
            }
        }, 0, 100); // Updates every 200 ms
    }

    /**
     * Updates the enemy's horizontal velocity to track the baker's position.
     */

    private void track() {
        if (target != null) {
            float targetX = target.getPosition().x;
            float currentX = this.getPosition().x;

            float direction = targetX > currentX ? 3.5f : -3.5f;
            this.setLinearVelocity(new Vec2(direction, this.getLinearVelocity().y));

            if(this.getPosition().y < -11.5f){
                this.applyImpulse(new Vec2(0,200));
            }
        }
    }
}
