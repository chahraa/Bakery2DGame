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
    private final Shoot shootEnemy;

    public Level2(Game game) {
        super(game);
        this.baker = new Baker(this);
        this.enemy1 = new Enemy(this, -9, 7);
        this.enemy2 = new BouncingEnemy(this, 6, -1);
        this.flyingEnemy = new FlyingEnemy(this, 0, 4);
        this.collisionsControl = new CollisionsControl(baker, 2);
        this.shootEnemy = new Shoot(this);
        createPlatforms();
        baker.addCollisionListener(collisionsControl);
        new IngredientSetup(this, 2);
    }

    private void createPlatforms() {
        Object[][] platforms = {
                {new Vec2(0, -12f), 12.5f, 1.3f, "data/platform.jpg", 2.5f},
                {new Vec2(-6, -3f), 3.5f, 1.2f, "data/jump.png", 4f},
                {new Vec2(6, 1f), 2.5f, 1.2f, "data/jump.png", 4.5f},
                {new Vec2(-8, 4.5f), 4.5f, 0.6f, "data/jump.png", 1.2f},
                {new Vec2(4, 6.5f), 3.5f, 0.6f, "data/jump.png", 1.2f}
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
    public BouncingEnemy getEnemy2(){return enemy2;}
    public CollisionsControl getCollisionsControl() { return collisionsControl; }
    public boolean isCompleted() { return collisionsControl.isRecipeComplete(); }
}