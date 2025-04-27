
package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;

import javax.swing.Timer;
import javax.swing.AbstractAction;
import java.awt.event.ActionEvent;
import java.util.Random;


/**
 * The Level4 class represents the fourth level of the bakery game (Cannelle / Final Boss).
 */
public class Level4 extends Gamelevels {
    private final Baker baker;
    private final Enemy enemy1;
    private final TrackingEnemy trackingEnemy;
    private final BouncingEnemy b1;
    private final CollisionsControl collisionsControl;
    private Timer fireRainTimer;
    private final Random random = new Random();
    IngredientSetup distribute = new IngredientSetup(this,4);

    /**
     * Creates and populates Level 4 with baker, multiple enemies, falling projectiles, and complex platforms.
     *
     * @param game The main Game instance.
     */
    public Level4(Game game) {
        super(game);
        this.baker = new Baker(this,-12,-1,4);
        this.enemy1 = new Enemy(this, -30, 6,4,"data/mushroom.png",3);
        this.trackingEnemy = new TrackingEnemy(this, baker, 0, -4);
        this.b1 = new BouncingEnemy(this, -10, 15);
        this.collisionsControl = new CollisionsControl(baker, 4,game);
        createPlatforms();
        Rain();
        baker.addCollisionListener(collisionsControl);
        new IngredientSetup(this, 4);

    }

    /**
     * Creates multiple static platforms and challenging obstacles for Level 4.
     */
    private void createPlatforms() {
        Object[][] platforms = {
                {new Vec2(0, -15.9f), 25.5f, 2.5f, "data/platform.jpg", 3.5f},
                {new Vec2(-20.2f,0),30f,0.1f,"data/platform.jpg",0.1f},
                {new Vec2(20.2f,0),30f,0.1f,"data/platform.jpg",0.1f},
                {new Vec2(-10, -6f), 3f, 0.7f, "data/platform2.png", 3.5f},     // First jump
                {new Vec2(10, -6f), 3f, 0.7f, "data/platform2.png", 3.5f},
                {new Vec2(-6, 0f), 2.5f, 0.6f, "data/platform2.png", 3.5f},
                {new Vec2(6, 0f), 2.5f, 0.6f, "data/platform2.png", 3.5f},
                {new Vec2(0, 4f), 4f, 0.6f, "data/platform2.png", 4.5f},       // Middle top
                {new Vec2(-12, 8f), 2.5f, 0.6f, "data/platform2.png", 4.5f},
                {new Vec2(12, 8f), 2.5f, 0.6f, "data/platform2.png", 4.5f},
                {new Vec2(0, 10f), 3.5f, 0.5f, "data/platform2.png", 4.8f},     // High center
        };

        for (Object[] p : platforms) {
            BoxShape shape = new BoxShape((float) p[1], (float) p[2]);
            StaticBody platform = new StaticBody(this, shape);
            platform.setPosition((Vec2) p[0]);
            platform.addImage(new BodyImage((String) p[3], (float) p[4]));
            if(p[1].equals(30f)){
                platform.rotateDegrees(90);

            }
        }

    }
    /**
     * Starts the fire rain attack where firebugs randomly spawn and fall from the sky.
     */
    private void Rain() {
        fireRainTimer = new Timer(1000, new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                DynamicBody rain = new DynamicBody(Level4.this, new CircleShape(0.6f));
                rain.setPosition(new Vec2(random.nextFloat() * 30 - 15, 16));
                rain.setGravityScale(5);
                rain.addImage(new BodyImage("data/fall.png", 1.5f));


                // Check periodically if fireball hit ground
                Timer destroyTimer = new Timer(50, new AbstractAction() {
                    @Override
                    public void actionPerformed(ActionEvent ev) {
                        if (rain.getPosition().y < -12.5f) {
                            rain.destroy();
                            ((Timer) ev.getSource()).stop();
                        }
                    }
                });
                destroyTimer.start();
            }
        });
        fireRainTimer.setRepeats(true);
        fireRainTimer.start();
    }

    public Baker getBaker() { return baker; }
    public Enemy getEnemy() { return enemy1; }
    public CollisionsControl getCollisionsControl() { return collisionsControl; }
    public boolean isCompleted() { return collisionsControl.isRecipeComplete(); }


}