
package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.util.Timer;
import java.util.TimerTask;

// Jumps from one side to another like a spring enemy
/**
 * The JumpingEnemy class represents an enemy that jumps horizontally from side to side like a spring.
 */
public class JumpingEnemy extends Walker {
    private static final Shape shape = new BoxShape(0.9f, 0.5f);
    private static final BodyImage image = new BodyImage("data/enemy2.png", 2f);
    private final float power = 10f;
    private boolean right = true;

    /**
     * Constructs a new JumpingEnemy at a specified position.
     *
     * @param world The game world where the enemy lives.
     * @param x The starting x-position.
     * @param y The starting y-position.
     */
    public JumpingEnemy(World world, float x, float y) {
        super(world, shape);
        addImage(image);
        setPosition(new Vec2(x, y));

        Timer timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                jump();
            }
        }, 0, 1500); // Jumps every 1.5 seconds
    }

    /**
     * Makes the enemy jump horizontally in alternating directions every 1.5 seconds.
     */
    private void jump() {
        float horizontalImpulse = right ? 6f : -6f;
        this.setLinearVelocity(new Vec2(horizontalImpulse, power));
        right = !right;
    }
}