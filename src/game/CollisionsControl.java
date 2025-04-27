
package game;

import city.cs.engine.CollisionEvent;
import city.cs.engine.CollisionListener;
import org.jbox2d.common.Vec2;

import javax.swing.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * The CollisionsControl class handles all collision events between the baker and other game objects.
 * Manages ingredient collection, health loss, recipe completion, and player defeat.
 */

public class CollisionsControl implements CollisionListener {
    private final Baker baker;
    private final Map<String, Integer> ingredients;
    private final Recipe currentRecipe;
    private final Set<String> collectedIngredients;
    private boolean recipeComplete = false;
    private final int level;
    private final Game game;
    SoundController sound = new SoundController();

    /**
     * Creates a CollisionsControl for the given baker and game level.
     *
     * @param baker The player character.
     * @param level The current game level.
     * @param game The main Game object to allow level restarts.
     */
    public CollisionsControl(Baker baker, int level,Game game) {
        this.baker = baker;
        this.level = level;
        this.currentRecipe = new Recipe(level);
        this.ingredients = new HashMap<>();
        this.collectedIngredients = new HashSet<>();
        this.game =game;
    }

    /**
     * Handles collision logic when the baker interacts with objects like ingredients, enemies, knives, and special platforms.
     *
     * @param e The collision event.
     */
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Ingredients) {
            sound.playabit("data/collectable.wav");
            Ingredients ingredient = (Ingredients) e.getOtherBody();
            String imagePath = ingredient.getImagePath();
            collectedIngredients.add(imagePath);
            ingredients.put(imagePath, ingredients.getOrDefault(imagePath, 0) + 1);
            ingredient.destroy();

            if (currentRecipe.complete(collectedIngredients)) {
                sound.playabit("data/completele.wav");
                String message = switch (level) {
                    case 1 -> "Yay! You just made Banana Bread!";
                    case 2 -> "Sweet! your cookie recipe is complete!";
                    case 3 -> "Delicious! blueberry muffin is ready!";
                    case 4 -> "Well done! a cannelle is served!";
                    default -> "Recipe complete!";
                };
                JOptionPane.showMessageDialog(null, message);
                recipeComplete = true;
                collectedIngredients.clear();
                ingredients.clear();
            }
        }
        else if (e.getOtherBody() instanceof Enemy) {
            JOptionPane.showMessageDialog(null, "Game Over! The baker has been defeated an ingredient guard");
            sound.playabit("data/lost.wav");
            game.restartLevel();
        }
        else if (e.getOtherBody() instanceof BouncingEnemy) {
            JOptionPane.showMessageDialog(null, "You got crushed by a bouncing enemy! Their timing is deadly!");
            sound.playabit("data/lost.wav");
            game.restartLevel();
        }
        else if (e.getOtherBody() instanceof Shoot) {
            JOptionPane.showMessageDialog(null, "Game Over! you were hit by a fly! ");
            sound.playabit("data/lost.wav");
            game.restartLevel();
        }

        else if (e.getOtherBody() instanceof JumpingEnemy) {
            JOptionPane.showMessageDialog(null, "Game Over! A jumping enemy stomped right onto you!");
            sound.playabit("data/lost.wav");
            System.exit(0);
        }
        else if (e.getOtherBody() instanceof Projectile) {
            JOptionPane.showMessageDialog(null, "Game Over! You were hit by a fire ball!");
            sound.playabit("data/lost.wav");
            game.restartLevel();
        }

        else if (e.getOtherBody() instanceof FlyingEnemy) {
            JOptionPane.showMessageDialog(null, "Game Over! You got caught!");
            sound.playabit("data/lost.wav");
            game.restartLevel();
        }
        else if (e.getOtherBody() instanceof TrackingEnemy) {
            JOptionPane.showMessageDialog(null, "Tracked and caught! That enemy never let up!");
            sound.playabit("data/lost.wav");
            game.restartLevel();
        }
        else if (e.getOtherBody().getName() != null && e.getOtherBody().getName().equals("Knife")) {
            System.out.println("Player hit by knife!");
            baker.decreaseHealth(1);
        }
        else if(e.getOtherBody().getName() != null && e.getOtherBody().getName().equals("jumper")) {
            sound.playabit("data/collectable.wav");
            baker.jump(22);
        }
    }



    public Map<String, Integer> getIngredientProgress() {
        return ingredients;
    }

    public boolean isRecipeComplete() {
        return recipeComplete;
    }

}

