package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;

public class GameWorld extends World {
    private final Baker baker;
    private final Enemy enemy;
    private final CollisionsControl collisionsControl;
    private final Shoot shootEnemy;  // R


    public GameWorld() {
        this.baker = new Baker(this);
        this.enemy = new Enemy(this, -10, 6.7f);
        this.collisionsControl = new CollisionsControl(baker);
        this.shootEnemy = new Shoot(this);

        createPlatforms();

        baker.addCollisionListener(collisionsControl);

        IngredientSetup spawner = new IngredientSetup(this);
    }


    private void createPlatforms() {

        Object[][] platforms = {
                {new Vec2(0, -12f), 12.5f, 1.3f, "data/platform.jpg", 2.7f},
                {new Vec2(-6.8f, -5f), 2.5f, 1.2f, "data/jump.png", 4f},
                {new Vec2(6.8f, 0f), 3.5f, 1.2f, "data/jump.png", 5.5f},
                {new Vec2(-9, 6.5f), 7.2f, 0.6f, "data/platform.jpg", 1.2f}
        };

        for (Object[] p : platforms) {
            BoxShape shape = new BoxShape((float) p[1], (float) p[2]);
            StaticBody platform = new StaticBody(this, shape);
            platform.setPosition((Vec2) p[0]);
            platform.addImage(new BodyImage((String) p[3], (float) p[4]));
        }


        BoxShape knifeShape = new BoxShape(0.9f, 0.8f);
        StaticBody knife = new StaticBody(this, knifeShape);
        knife.addImage(new BodyImage("data/knife.png", 2.5f));
        knife.setPosition(new Vec2(6.8f, 2.2f));
        knife.setName("Knife");

    }

    public Baker getBaker() {
        return baker;
    }
    public Enemy getEnemy(){
        return enemy;
    }
    public CollisionsControl getCollisionsControl() {
        return collisionsControl;
    }
}

