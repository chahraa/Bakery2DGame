package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import java.util.Timer;
import java.util.TimerTask;

public class TrackingEnemy extends Walker {
    private static final Shape shape = new BoxShape(1f, 0.6f);
    private static final BodyImage image = new BodyImage("data/enemy2.png", 2f);
    private final Baker target;

    public TrackingEnemy(World world, Baker bakerTarget, float x, float y) {
        super(world, shape);
        addImage(image);
        setPosition(new Vec2(x, y));
        this.target = bakerTarget;

        Timer timer = new Timer();
        timer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                trackTarget();
            }
        }, 0, 200); // Updates every 200 ms
    }

    private void trackTarget() {
        if (target != null) {
            float targetX = target.getPosition().x;
            float currentX = this.getPosition().x;

            float direction = targetX > currentX ? 3.5f : -3.5f;
            this.setLinearVelocity(new Vec2(direction, this.getLinearVelocity().y));
        }
    }
}
