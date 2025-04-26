// --- Level3.java ---
package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.swing.*;

public class Level3 extends Gamelevels {
    private final Baker baker;
    private final JumpingEnemy jumper1;
    private final Enemy enemy2;
    private final FlyingEnemy flyingEnemy1;
    private final CollisionsControl collisionsControl;

    public Level3(Game game) {
        super(game);
        createPlatforms();
        this.baker = new Baker(this,-2,-8,3 );
        this.jumper1 = new JumpingEnemy(this, -10, 6.5f);
        this.enemy2 = new Enemy(this, 4f, 6,3,"data/medusa.png",4);
        this.flyingEnemy1 = new FlyingEnemy(this, -18.6f, 0);
        this.collisionsControl = new CollisionsControl(baker, 3,game);
        IngredientSetup distribute = new IngredientSetup(this,3);

        baker.addCollisionListener(collisionsControl);
        new IngredientSetup(this, 3);
        new javax.swing.Timer(2000, event -> { // fires every 2 seconds
            Projectile p = new Projectile(this);// create new projectile
            p.fire(new Vec2(-20, 12.5f), new Vec2(12, 0.1f)); // fire it
            // Destroy when it leaves screen
            new javax.swing.Timer(10, destroyEvent -> {
                if (p.getPosition().x > 19) {
                    p.destroy();
                    ((Timer) destroyEvent.getSource()).stop();
                }
            }).start();
        }).start();

    }

    private void createPlatforms() {
        Object[][] platforms = {
                {new Vec2(0, -16.9f), 25.5f, 2.5f, "data/platform.jpg", 3.5f},
                {new Vec2(-4, -4f), 1.4f, 1.8f, "data/pinkplat.png", 3.2f},
                {new Vec2(4, 3.5f), 1.8f, 2f, "data/pinkplat.png", 3.8f},
                {new Vec2(10, 10.5f), 1.4f, 1.5f, "data/pinkplat.png", 3.4f},


        };

        Object[][] stairs = {
                {new Vec2(-20.2f,0),30f,0.1f,"data/platform.jpg",0.1f},
                {new Vec2(20.2f,0),30f,0.1f,"data/platform.jpg",0.1f},
                {new Vec2(-18.6f,-19),19.3f,1.5f,"data/platform.jpg",3.15f},
                {new Vec2(-15.6f,-23),19.3f,1.5f,"data/platform.jpg",3.15f},
                {new Vec2(-12.7f,-29),19.3f,1.5f,"data/platform.jpg",3.15f},

        };

        for (Object[] p : platforms) {
            BoxShape shape = new BoxShape((float) p[1], (float) p[2]);
            StaticBody platform = new StaticBody(this, shape);
            platform.setPosition((Vec2) p[0]);
            platform.addImage(new BodyImage((String) p[3], (float) p[2] * 2));
        }

        for(Object[] p : stairs) {
            BoxShape shape = new BoxShape((float) p[1], (float) p[2]);
            StaticBody stair = new StaticBody(this, shape);
            stair.setPosition((Vec2) p[0]);
            stair.rotateDegrees(90);
            stair.addImage(new BodyImage((String) p[3], (float) p[4]));


        }

        StaticBody jumper = new StaticBody(this, new BoxShape(1.2f, 1.1f));
        jumper.setPosition(new Vec2(17, -12.6f));
        jumper.addImage(new BodyImage("data/platform.jpg", 0.1f));
        jumper.setName("jumper");


        // Create a small rotating platform
        StaticBody rotatingPlatform = new StaticBody(this, new BoxShape(1.5f, 0.4f));
        rotatingPlatform.setPosition(new Vec2(-2, 2.8f));
        rotatingPlatform.setAlwaysOutline(true);

        BodyImage rotatingImage = new BodyImage("data/jump.png", 6.2f);
        AttachedImage attached = rotatingPlatform.addImage(rotatingImage);

        new javax.swing.Timer(1000, e -> {
            if (rotatingPlatform.getWorld() != null) {
                attached.setRotation(attached.getRotation() + 1.4f); // rotate 5° every 20ms → full circle in ~1.5s
            }
        }).start();


    }

    public Baker getBaker() { return baker; }
    public Enemy getEnemy() { return enemy2; }
    public CollisionsControl getCollisionsControl() { return collisionsControl; }
    public boolean isCompleted() { return collisionsControl.isRecipeComplete(); }


}