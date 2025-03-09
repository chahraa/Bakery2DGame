package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import java.util.Timer;
import java.util.TimerTask;

// This class lets all the ingredients pop in the world at different timings in different positions
public class IngredientSetup {
    private final World world;
    private final Timer timer;
    private final String[] ingredientImages = {
            "data/banana.png",
            "data/egg.png",
            "data/flour_base.png",
            "data/butter.png",
            "data/oats_base.png"
    };
    private final Vec2[] positions = {
            new Vec2(-11.2f, 8f),
            new Vec2(-3, -10),
            new Vec2(-6.8f,-3.5f),
            new Vec2(8, -7),
            new Vec2(8.5f,1.8f),

    };
    private final int[] Delays = {1000, 4000, 8000, 12000, 16000, 20000}; //  different times

    // Constructor
    public IngredientSetup(World world) {
        this.world = world;
        this.timer = new Timer();
        IngredientsDelay();
    }


    private void IngredientsDelay() {
        for (int i = 0; i < ingredientImages.length; i++) {
            int delay = Delays[i]; // Get the delay for this ingredient
            String imagePath = ingredientImages[i];
            Vec2 position = positions[i];

            // schedule a timer between each ingredient setup
            timer.schedule(new TimerTask() {
                @Override
                public void run() {
                    new Ingredients(world, imagePath, position.x, position.y);
                }
            }, delay);
        }
    }

}

