package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.swing.*;

// this class creates an enemy (mad carrot) in the world
public class Enemy extends Walker {
    private static final Shape shape = new PolygonShape(-0.1f,1.7f, 1.36f,-1.34f, -1.37f,-1.35f, -0.1f,1.7f);
    private static final BodyImage image = new BodyImage("data/enemy2.png",3);



    public Enemy(World world,float x,float y,int curlevel) {
        super(world, shape);
        addImage(image);
        setPosition(new Vec2(x,y));
        if(curlevel==2) {
            new Timer(3500, e -> shootProjectile()).start();
        }
    }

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
