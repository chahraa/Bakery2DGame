package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.util.Timer;
import java.util.TimerTask;

// Bounces up and down repeatedly
/**
 * The BouncingEnemy class represents an enemy that continuously bounces up and down.
 */
public class BouncingEnemy extends Walker {
    private static final Shape shape = new BoxShape(0.9f, 0.5f);
    private static final BodyImage image = new BodyImage("data/3fen.png", 2f);
    private final float speed = 9f;
    private boolean up = true;

    /**
     * Creates a BouncingEnemy with a fixed bounce speed and movement.
     *
     * @param world The physics world where the enemy lives.
     * @param x The initial x-coordinate.
     * @param y The initial y-coordinate.
     */
    public BouncingEnemy(World world, float x, float y) {
        super(world, shape);
        addImage(image);
        setPosition(new Vec2(x, y));

        Timer timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                bounce();
            }
        }, 0, 1000); // Adjust bounce frequency
    }

    /**
     * Makes the enemy bounce up and down every second.
     */
    private void bounce() {
        if (up) {
            this.setLinearVelocity(new Vec2(0, speed));
        } else {
            this.setLinearVelocity(new Vec2(0, -speed));
        }
        up = !up;
    }
}
