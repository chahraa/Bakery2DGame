// --- Level4.java ---
package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Level4 extends Gamelevels {
    private final Baker baker;
    private final Enemy enemy1, enemy2, enemy3;
    private final TrackingEnemy trackingEnemy;
    private final FlyingEnemy flyingEnemy1, flyingEnemy2;
    private final CollisionsControl collisionsControl;
    private final Shoot shootEnemy1, shootEnemy2;

    public Level4(Game game) {
        super(game);
        this.baker = new Baker(this);
        this.enemy1 = new Enemy(this, -7, 6);
        this.enemy2 = new Enemy(this, 8, -2);
        this.enemy3 = new Enemy(this, -6, -5);
        this.trackingEnemy = new TrackingEnemy(this, baker, 0, 3);
        this.flyingEnemy1 = new FlyingEnemy(this, -4, 5);
        this.flyingEnemy2 = new FlyingEnemy(this, 6, 7);
        this.collisionsControl = new CollisionsControl(baker, 4);
        this.shootEnemy1 = new Shoot(this);
        this.shootEnemy2 = new Shoot(this);
        createPlatforms();
        baker.addCollisionListener(collisionsControl);
        new IngredientSetup(this, 4);
    }

    private void createPlatforms() {
        Object[][] platforms = {
                {new Vec2(0, -12f), 12.5f, 1.3f, "data/platform.jpg", 2.5f},
                {new Vec2(-5, -6f), 3.5f, 1.2f, "data/jump.png", 4f},
                {new Vec2(6, -2f), 2.5f, 1.2f, "data/jump.png", 4.5f},
                {new Vec2(-8, 3f), 6f, 0.6f, "data/jump.png", 1.2f},
                {new Vec2(7, 5.5f), 4f, 0.6f, "data/jump.png", 1.2f},
                {new Vec2(-10, 7f), 3f, 0.6f, "data/jump.png", 1.2f}
        };

        for (Object[] p : platforms) {
            BoxShape shape = new BoxShape((float) p[1], (float) p[2]);
            StaticBody platform = new StaticBody(this, shape);
            platform.setPosition((Vec2) p[0]);
            platform.addImage(new BodyImage((String) p[3], (float) p[4]));
        }
    }

    public Baker getBaker() { return baker; }
    public Enemy getEnemy() { return enemy1; }
    public CollisionsControl getCollisionsControl() { return collisionsControl; }
    public boolean isCompleted() { return collisionsControl.isRecipeComplete(); }
}