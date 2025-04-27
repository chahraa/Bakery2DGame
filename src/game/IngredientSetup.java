
package game;

import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.util.Timer;
import java.util.TimerTask;

/**
 * The IngredientSetup class dynamically puts ingredients at timed intervals during each level
 */
public class IngredientSetup {
    private final World world;
    private final Timer timer;

    // Updated ingredient images and positions based on level
    private String[] images;
    private Vec2[] positions;
    private int[] delays ;  // Different times

    /**
     * Creates an IngredientSetup for the specified world and level.
     *
     * @param world The world to add ingredients into.
     * @param level The current level number to determine which ingredients to spawn.
     */
    public IngredientSetup(World world, int level) {
        this.world = world;
        this.timer = new Timer();

        // Set up ingredients and positions based on level
        setUpIngredients(level);

        // Schedule ingredients to appear in the first level
        IngredientsDelay();

    }

    /**
     * Sets up the images and positions of ingredients based on the level.
     *
     * @param level The current level.
     */
    private void setUpIngredients(int level) {
        // Set up ingredients and positions for each level
        switch (level) {
            case 1: // Banana Bread Recipe (Level 1)
                images = new String[] {
                        "data/banana.png",
                        "data/egg.png",
                        "data/flour.png",
                        "data/butter.png",
                        "data/oats_base.png"
                };
                positions = new Vec2[] {
                        new Vec2(-11.2f, 8f),
                        new Vec2(-3, -10),
                        new Vec2(-6.8f,-3.5f),
                        new Vec2(8, -7),
                        new Vec2(8.5f,1.8f)
                };
                delays = new int[]{1000, 4000, 8000, 12000, 16000};
                break;
            case 2:
                images = new String[] {
                        "data/choc.png",
                        "data/butter.png",
                        "data/egg.png",
                        "data/sugar.png",
                        "data/vanilla.png",
                        "data/flour.png"
                };
                positions = new Vec2[] {
                        new Vec2(-15.5f, 11.5f),
                        new Vec2(-15.5f, -6),
                        new Vec2(0f, 11.3f),
                        new Vec2(-15.5f, 0f),
                        new Vec2(18f, -11f),
                        new Vec2(15f, 1f)
                };
                delays = new int[]{1000, 3000, 5000, 7000, 9000, 11000};
                break;
            case 3:
                images = new String[] {
                        "data/flour.png",
                        "data/sugar.png",
                        "data/oil.png",
                        "data/milk.png",
                        "data/egg.png",
                        "data/blue.png"
                };
                positions = new Vec2[] {
                        new Vec2(-18.6f, 0f),
                        new Vec2(-15.6f, -2),
                        new Vec2(17f, -11.5f),
                        new Vec2(10, 12.5f),
                        new Vec2(-12.7f, -8.5f),
                        new Vec2(-4.5f, -1f),
                };
                delays = new int[]{1000, 3000, 5000, 7000, 9000, 11000};
                break;
            case 4:
                images = new String[] {
                        "data/vanilla.png",
                        "data/milk.png",
                        "data/sugar.png",
                        "data/flour.png",
                        "data/butter.png",
                        "data/egg.png",
                        "data/caramel.png"
                };
                positions = new Vec2[] {
                        new Vec2(-10, -13.5f),
                        new Vec2(10, -4.5f),
                        new Vec2(-6, 1.5f),
                        new Vec2(6, 1.5f),
                        new Vec2(0, 5.5f),
                        new Vec2(-12, 9.5f),
                        new Vec2(12, 9.5f)
                };
                delays = new int[]{1000, 2000, 3000, 4000, 5000, 6000, 7000};
                break;
            default:
                throw new IllegalArgumentException("Invalid level: " + level);
        }
    }

    /**
     * Handles  ingredients set up onto the world after certain delay
     */
    private void IngredientsDelay() {
        for (int i = 0; i < images.length; i++) {
            int delay = (i < delays.length) ? delays[i] : 1000;
            String imagePath = images[i];
            Vec2 position = positions[i];

            new javax.swing.Timer(delay, e -> {
                new Ingredients(world, imagePath, position.x, position.y);
                ((javax.swing.Timer) e.getSource()).stop(); // stop the timer
            }).start();
        }
    }


}
