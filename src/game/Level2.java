
package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import javax.swing.*;

/**
 * The Level2 class represents the second level of the bakery game (Chocolate Chip Cookies).
 */
public class Level2 extends Gamelevels {
    private final Baker baker;
    private final Enemy enemy1;
    private final BouncingEnemy enemy2;
    private final CollisionsControl collisionsControl;
    private final Shoot fly;

    /**
     * Creates and populates Level 2 with the baker, enemies, ingredients, and platforms.
     *
     * @param game The main Game instance.
     */
    public Level2(Game game) {
        super(game);
        this.baker = new Baker(this,-8,-8,2);
        this.enemy1 = new Enemy(this, 15, -11,2,"data/dragon.png",6.5f);
        this.enemy2 = new BouncingEnemy(this, 10, 3);
        this.collisionsControl = new CollisionsControl(baker, 2,game);
        createPlatforms();
        baker.addCollisionListener(collisionsControl);
        IngredientSetup distribute = new IngredientSetup(this,2);
        this.fly = new Shoot(this);

    }

    /**
     * Creates platforms including rotating and tilted platforms for Level 2.
     */
    private void createPlatforms() {
        // create all regular platforms
        Object[][] platforms1 = {
                {new Vec2(-5, -12f), 15.5f, 1.3f, "data/platform.jpg", 2.5f},
                {new Vec2(20, -12f), 5.9f, 0.6f, "data/platform.jpg", 1.2f},
                {new Vec2(-15.5f, -8f), 4.5f, 0.6f, "data/jump3.png", 2.8f},
                {new Vec2(-15.5f, -2f), 4.5f, 0.6f, "data/jump3.png", 2.8f},
                {new Vec2(-20.2f,0),30f,0.1f,"data/platform.jpg",0.1f},
                {new Vec2(20.2f,0),30f,0.1f,"data/platform.jpg",0.1f},
        };

        // add them in a simple way
        for (Object[] p : platforms1) {
            BoxShape shape = new BoxShape((float) p[1], (float) p[2]);
            StaticBody platform = new StaticBody(this, shape);
            platform.setPosition((Vec2) p[0]);
            platform.addImage(new BodyImage((String) p[3], (float) p[4]));
            if(p[1].equals(30f)){
                platform.rotateDegrees(90);

            }
        }

        BoxShape shape = new BoxShape(9.5f, 0.6f);
        BoxShape s2 = new BoxShape(6.5f, 0.6f);
        StaticBody tilPlatform = new StaticBody(this, shape);
        StaticBody p2 = new StaticBody(this, s2);
        tilPlatform.setPosition(new Vec2(10, -2));
        p2.setPosition(new Vec2(-2, 10));
        tilPlatform.rotateDegrees(15);
        p2.rotateDegrees(-15);
        tilPlatform.addImage(new BodyImage("data/platform.jpg", 1.5f));
        p2.addImage(new BodyImage("data/platform.jpg", 1.3f));

        // Create a small rotating platform
        StaticBody rotatingPlatform = new StaticBody(this, new BoxShape(3.5f, 0.6f));
        rotatingPlatform.setPosition(new Vec2(-15.5f, 5f));

        BodyImage rotatingImage = new BodyImage("data/jump3.png", 2.8f);
        AttachedImage attached = rotatingPlatform.addImage(rotatingImage);

        new javax.swing.Timer(1000, e -> {
            if (rotatingPlatform.getWorld() != null) {
                attached.setRotation(attached.getRotation() + 1.4f); // rotate 5° every 20ms → full circle in ~1.5s
            }
        }).start();

    }

    public Baker getBaker() { return baker; }
    public Enemy getEnemy() { return enemy1; }
    public CollisionsControl getCollisionsControl() { return collisionsControl; }
    public boolean isCompleted() { return collisionsControl.isRecipeComplete(); }
}