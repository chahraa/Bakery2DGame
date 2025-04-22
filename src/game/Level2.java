// --- Level2.java ---
package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Level2 extends Gamelevels {
    private final Baker baker;
    private final Enemy enemy1;
    private final BouncingEnemy enemy2;
    private final FlyingEnemy flyingEnemy;
    private final CollisionsControl collisionsControl;

    public Level2(Game game) {
        super(game);
        this.baker = new Baker(this,-8,-8);
        this.enemy1 = new Enemy(this, 15, -11,2);
        this.enemy2 = new BouncingEnemy(this, 6, -1);
        this.flyingEnemy = new FlyingEnemy(this, 9, 10);
        this.collisionsControl = new CollisionsControl(baker, 2);
        createPlatforms();
        baker.addCollisionListener(collisionsControl);
        new IngredientSetup(this, 2);
    }

    private void createPlatforms() {
        // create all regular platforms
        Object[][] platforms1 = {
                {new Vec2(-5, -12f), 15.5f, 1.3f, "data/platform.jpg", 2.5f},
                {new Vec2(20, -12f), 6.9f, 0.6f, "data/platform.jpg", 1.2f},
                {new Vec2(-16, -8f), 4.5f, 0.6f, "data/jump.png", 1.2f},
                {new Vec2(-16, -2f), 4.5f, 0.6f, "data/jump.png", 1.2f},
                {new Vec2(-16, 5f), 4.5f, 0.6f, "data/jump.png", 1.2f},
                {new Vec2(-16, 10f), 4.5f, 0.6f, "data/jump.png", 1.2f},
        };

        // add them in a simple way
        for (Object[] p : platforms1) {
            BoxShape shape = new BoxShape((float) p[1], (float) p[2]);
            StaticBody platform = new StaticBody(this, shape);
            platform.setPosition((Vec2) p[0]);
            platform.addImage(new BodyImage((String) p[3], (float) p[4]));
            platform.setAlwaysOutline(true);
        }

        BoxShape shape = new BoxShape(12.5f, 0.6f);
        StaticBody tiltedPlatform = new StaticBody(this, shape);
        tiltedPlatform.setPosition(new Vec2(10, -2));
        tiltedPlatform.rotateDegrees(15);
        tiltedPlatform.addImage(new BodyImage("data/jump.png", 1.2f));
        tiltedPlatform.setAlwaysOutline(true);
    }

    public Baker getBaker() { return baker; }
    public Enemy getEnemy() { return enemy1; }
    public BouncingEnemy getEnemy2(){return enemy2;}
    public CollisionsControl getCollisionsControl() { return collisionsControl; }
    public boolean isCompleted() { return collisionsControl.isRecipeComplete(); }
}