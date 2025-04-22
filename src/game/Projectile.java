package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Projectile extends DynamicBody {
    private static final Shape shape = new BoxShape(0.4f, 0.3f);
    private static final BodyImage image = new BodyImage("data/cheese.png", 1f);

    public Projectile(World world) {
        super(world, shape);
        addImage(image);
        this.setGravityScale(0);
    }

    public void fire(Vec2 fromPosition, Vec2 velocity) {
        setPosition(fromPosition);
        setLinearVelocity(velocity);
    }
}
