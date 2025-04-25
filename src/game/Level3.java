// --- Level3.java ---
package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.swing.*;

public class Level3 extends Gamelevels {
    private final Baker baker;
    private final JumpingEnemy jumper1;
    private final Enemy enemy2, enemy3;
    private final FlyingEnemy flyingEnemy1;
    private final CollisionsControl collisionsControl;
    private final Projectile projectile;

    public Level3(Game game) {
        super(game);
        createPlatforms();
        this.baker = new Baker(this,-2,-8,3 );
        this.jumper1 = new JumpingEnemy(this, -10, 6.5f);
        this.enemy2 = new Enemy(this, 7, 0,3);
        this.enemy3 = new Enemy(this, -4, -3,3);
        this.flyingEnemy1 = new FlyingEnemy(this, 3, 6);
        this.collisionsControl = new CollisionsControl(baker, 3,game);
        baker.addCollisionListener(collisionsControl);
        new IngredientSetup(this, 3);
        projectile = new Projectile(this);
        new javax.swing.Timer(2000, event -> { // fires every 1 second
            Projectile p = new Projectile(this); // create new one each time
            p.fire(new Vec2(-20, 14f), new Vec2(12, 0.1f)); // start it

            // Remove when it leaves screen
            new javax.swing.Timer(10, destroyEvent -> {
                if (p.getPosition().x > 19) {
                    p.destroy();
                    ((Timer) destroyEvent.getSource()).stop(); // stop this destroy timer
                }
            }).start();
        }).start();
    }

    private void createPlatforms() {
        Object[][] platforms = {
                {new Vec2(0, -15.9f), 25.5f, 2.5f, "data/platform.jpg", 3.5f},
                {new Vec2(-4, -4f), 3.5f, 1.2f, "data/jump.png", 4.2f},
                {new Vec2(4, 3.5f), 3f, 1.2f, "data/jump.png", 4.5f},
                {new Vec2(10, 10.5f), 2.2f, 0.6f, "data/jump.png", 1.2f},


        };

        Object[][] stairs = {
                {new Vec2(-20.2f,0),30f,0.1f,"data/platform.jpg",0.1f},
                {new Vec2(20.2f,0),30f,0.1f,"data/platform.jpg",0.1f},
                {new Vec2(-18.6f,-13),13.3f,1.5f,"data/platform.jpg",0.1f},
                {new Vec2(-15.6f,-13),10.3f,1.5f,"data/platform.jpg",0.1f},
                {new Vec2(-12.7f,-13),4.3f,1.5f,"data/platform.jpg",0.1f},

        };

        for (Object[] p : platforms) {
            BoxShape shape = new BoxShape((float) p[1], (float) p[2]);
            StaticBody platform = new StaticBody(this, shape);
            platform.setPosition((Vec2) p[0]);
            platform.addImage(new BodyImage((String) p[3], (float) p[4]));
            platform.setAlwaysOutline(true);
        }

        for(Object[] p : stairs) {
            BoxShape shape = new BoxShape((float) p[1], (float) p[2]);
            StaticBody stair = new StaticBody(this, shape);
            stair.setPosition((Vec2) p[0]);
            stair.rotateDegrees(90);
            stair.addImage(new BodyImage((String) p[3], (float) p[4]));
            stair.setAlwaysOutline(true);

        }

        StaticBody jumper = new StaticBody(this, new BoxShape(1.2f, 1.1f));
        jumper.setPosition(new Vec2(17, -12.6f));
        jumper.addImage(new BodyImage("data/platform.jpg", 0.1f));
        jumper.setName("jumper");


    }

    public Baker getBaker() { return baker; }
    public Enemy getEnemy() { return enemy2; }
    public CollisionsControl getCollisionsControl() { return collisionsControl; }
    public boolean isCompleted() { return collisionsControl.isRecipeComplete(); }


}