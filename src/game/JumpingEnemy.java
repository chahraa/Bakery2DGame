package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.util.Timer;
import java.util.TimerTask;

// Jumps from one side to another like a spring enemy
public class JumpingEnemy extends Walker {
    private static final Shape shape = new BoxShape(0.9f, 0.5f);
    private static final BodyImage image = new BodyImage("data/enemy2.png", 2f);
    private final float jumpPower = 10f;
    private boolean jumpRight = true;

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

    private void jump() {
        float horizontalImpulse = jumpRight ? 6f : -6f;
        this.setLinearVelocity(new Vec2(horizontalImpulse, jumpPower));
        jumpRight = !jumpRight;
    }
}