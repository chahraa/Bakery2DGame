package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.util.Timer;
import java.util.TimerTask;

// Bounces up and down repeatedly
public class BouncingEnemy extends Walker {
    private static final Shape shape = new BoxShape(0.9f, 0.5f);
    private static final BodyImage image = new BodyImage("data/enemy2.png", 2f);
    private final float bounceSpeed = 9f;
    private boolean goingUp = true;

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

    private void bounce() {
        if (goingUp) {
            this.setLinearVelocity(new Vec2(0, bounceSpeed));
        } else {
            this.setLinearVelocity(new Vec2(0, -bounceSpeed));
        }
        goingUp = !goingUp;
    }
}
