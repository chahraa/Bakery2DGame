
package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

/**
 * The Projectile class represents a flame projectile fired by enemies.
 */
public class Projectile extends DynamicBody {
    private static final Shape shape = new BoxShape(0.4f, 0.3f);
    private static final BodyImage image = new BodyImage("data/flame.png", 4f);

    /**
     * Constructs a new Projectile with a fixed shape and image.
     *
     * @param world The world to add the projectile into.
     */
    public Projectile(World world) {
        super(world, shape);
        addImage(image);
        this.setGravityScale(0);
    }

    /**
            * Fires the projectile from a given position with a specified velocity.
     *
     * @param fromPosition Starting position.
     * @param velocity Velocity  to fire the projectile.
     */
    public void fire(Vec2 fromPosition, Vec2 velocity) {
        setPosition(fromPosition);
        setLinearVelocity(velocity);
    }
}
