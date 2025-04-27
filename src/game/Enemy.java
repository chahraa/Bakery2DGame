
package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.swing.*;

// this class creates an enemy (mad carrot) in the world
/**
 * The Enemy class represents a walking or non-walking enemy in the game.
 *
 * It can optionally shoot projectiles in certain levels.
 */
public class Enemy extends Walker {
    private static final Shape shape = new PolygonShape(-0.1f,1.7f, 1.36f,-1.34f, -1.37f,-1.35f, -0.1f,1.7f);

    /**
     * Constructs a new Enemy with a given image, position, and level behavior.
     *
     * @param world The game world where the enemy lives.
     * @param x Initial x-position of the enemy.
     * @param y Initial y-position of the enemy.
     * @param curlevel The current level number (used to determine behavior).
     * @param image Path to the enemy's image file.
     * @param imlength The scale (height) of the enemy's image.
     */
    public Enemy(World world,float x,float y,int curlevel,String image,float imlength) {
        super(world, shape);
        addImage(new BodyImage(image,imlength));
        setPosition(new Vec2(x,y));
        if(curlevel==2) {
            new Timer(3500, e -> shootProjectile()).start();
        }
    }

    /**
     * Makes the enemy shoot a projectile to the left in level 2.
     * Only active for one level
     */
    private void shootProjectile() {
        if (getWorld() == null) return;

        try {
            Vec2 startPos = getPosition().sub(new Vec2(2.5f, 0)); // farther left
            Projectile projectile = new Projectile(getWorld());
            projectile.fire(startPos, new Vec2(-12, 0.5f)); // faster left
            new Timer(20, event -> {
                if (projectile.getPosition().x < -15) {
                    projectile.destroy();
                }
            }).start();

        }
        catch (Exception e) {
            System.err.println("[Enemy] Failed to shoot projectile: " + e.getMessage());
        }
    }



}
