// --- Level3.java ---
package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class Level3 extends Gamelevels {
    private final Baker baker;
    private final JumpingEnemy jumper1;
    private final Enemy enemy2, enemy3;
    private final FlyingEnemy flyingEnemy1;
    private final CollisionsControl collisionsControl;
    private final Shoot shootEnemy1, shootEnemy2;

    public Level3(Game game) {
        super(game);
        this.baker = new Baker(this);
        this.jumper1 = new JumpingEnemy(this, -10, 6.5f);
        this.enemy2 = new Enemy(this, 7, 0);
        this.enemy3 = new Enemy(this, -4, -3);
        this.flyingEnemy1 = new FlyingEnemy(this, 3, 6);
        this.collisionsControl = new CollisionsControl(baker, 3);
        this.shootEnemy1 = new Shoot(this);
        this.shootEnemy2 = new Shoot(this);
        createPlatforms();
        baker.addCollisionListener(collisionsControl);
        new IngredientSetup(this, 3);
    }

    private void createPlatforms() {
        Object[][] platforms = {
                {new Vec2(0, -12f), 12.5f, 1.3f, "data/platform.jpg", 2.7f},
                {new Vec2(-4, -4f), 3.5f, 1.2f, "data/jump.png", 4.2f},
                {new Vec2(6, 2.5f), 3f, 1.2f, "data/jump.png", 4.5f},
                {new Vec2(-8, 5.5f), 6f, 0.6f, "data/jump.png", 1.2f},
                {new Vec2(8, -2f), 2.5f, 1.2f, "data/jump.png", 1.2f}
        };

        for (Object[] p : platforms) {
            BoxShape shape = new BoxShape((float) p[1], (float) p[2]);
            StaticBody platform = new StaticBody(this, shape);
            platform.setPosition((Vec2) p[0]);
            platform.addImage(new BodyImage((String) p[3], (float) p[4]));
        }
    }

    public Baker getBaker() { return baker; }
    public Enemy getEnemy() { return enemy2; }
    public CollisionsControl getCollisionsControl() { return collisionsControl; }
    public boolean isCompleted() { return collisionsControl.isRecipeComplete(); }

}