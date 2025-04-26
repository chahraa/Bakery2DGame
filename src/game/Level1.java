package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.swing.*;

// a game world that extends the world class
public class Level1 extends Gamelevels {
    private final Baker baker; // baker object
    private final Enemy enemy; // enemy object
    private final CollisionsControl collisionsControl;
//    private final Shoot shootEnemy;

    // constructor
    public Level1(Game game) {
        super(game);
        this.baker = new Baker(this,-2,-1,1); // add a baker to the world
        this.enemy = new Enemy(this, -10, 6.7f,1,"data/enemy2.png",3); // add mad carrot
        this.collisionsControl = new CollisionsControl(baker,1,game); // add collision listener of baker
//        this.shootEnemy = new Shoot(this); // add cheese enemy
        createPlatforms(); // populate the world with platforms
        baker.addCollisionListener(collisionsControl); // add a collision listen to baker
        IngredientSetup distribute = new IngredientSetup(this,1);
    // put ingredients in random positions in the world
    }

    // create all platforms of the game
    private void createPlatforms() {
        // different positions and different sizes and different images f each
        Object[][] platforms = {
                {new Vec2(0, -12f), 12.5f, 1.3f, "data/platform.jpg", 2.7f},
                {new Vec2(-6.8f, -5f), 2.5f, 1.2f, "data/jump.png", 4f},
                {new Vec2(6.8f, 0f), 3.5f, 1.2f, "data/jump.png", 5.5f},
                {new Vec2(-9, 6.5f), 7.2f, 0.6f, "data/platform.jpg", 1.2f},
                {new Vec2(-20.2f,0),30f,0.1f,"data/platform.jpg",0.1f},
                {new Vec2(20.2f,0),30f,0.1f,"data/platform.jpg",0.1f},
        };
        // a loop to create all platforms
        for (Object[] p : platforms) {
            BoxShape shape = new BoxShape((float) p[1], (float) p[2]);
            StaticBody platform = new StaticBody(this, shape);
            platform.setPosition((Vec2) p[0]);
            platform.addImage(new BodyImage((String) p[3], (float) p[4]));
            if(p[1].equals(30f)){
                platform.rotateDegrees(90);

            }
        }
        // add a static knife to the world
        BoxShape knifeShape = new BoxShape(0.9f, 0.8f);
        StaticBody knife = new StaticBody(this, knifeShape);
        knife.addImage(new BodyImage("data/knife.png", 2.5f));
        knife.setPosition(new Vec2(6.8f, 2.2f));
        knife.setName("Knife");



    }

    // get the baker from the class
    public Baker getBaker() {
        return baker;
    }

    // get the enemy from the class
    public Enemy getEnemy(){
        return enemy;
    }

    // get the collision control object
    public CollisionsControl getCollisionsControl() {
        return collisionsControl;
    }

    public boolean isCompleted() {
        return collisionsControl.isRecipeComplete();
    }
}

