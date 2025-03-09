package game;
import city.cs.engine.CollisionEvent;
import city.cs.engine.CollisionListener;
import javax.swing.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;


public class CollisionsControl implements CollisionListener {
    private final Baker baker;
    private Map<String, Integer> ingredientProgress;
    private final Recipe currentRecipe;
    private Set<String> collectedIngredients;
    private final String[] ingredientImages = {
            "data/banana.png",
            "data/egg.png",
            "data/flour_base.png",
            "data/butter.png",
            "data/oats_base.png"
    };

    public CollisionsControl(Baker baker) {
        this.baker = baker;
        this.ingredientProgress = new HashMap<>();
        this.collectedIngredients = new HashSet<>();
        this.currentRecipe = new Recipe();

        for (String image : ingredientImages) {
            ingredientProgress.put(image, 0);
        }

    }
    public void collide(CollisionEvent e) {
        if (e.getOtherBody() instanceof Ingredients) {  // Check if Baker collides with an ingredient
            Ingredients ingredient = (Ingredients) e.getOtherBody();
            String imagePath = ingredient.getImagePath();


            collectedIngredients.add(imagePath);
            ingredientProgress.put(imagePath, ingredientProgress.get(imagePath) + 1);

            ingredient.destroy();


            if (currentRecipe.complete(collectedIngredients)) {
                JOptionPane.showMessageDialog(null, "Yay! You just Completed a Recipe, The Banana Bread is ready!");
                collectedIngredients.clear(); // Reset for next recipe
                for (String image : ingredientImages) {
                    ingredientProgress.put(image, 0);
                }
                System.exit(0);

            }

        }
        else if (e.getOtherBody() instanceof Enemy) {
            JOptionPane.showMessageDialog(null, "Game Over! The baker has been defeated!");
            System.exit(0);

        }
        else if (e.getOtherBody() instanceof Shoot) {
            JOptionPane.showMessageDialog(null, "Game Over! The baker was hit by a cheese shot!");
            System.exit(0);
        }
        else if (e.getOtherBody().getName() != null && e.getOtherBody().getName().equals("Knife")) {
            System.out.println("Player hit by knife!");
            baker.decreaseHealth(1); // Decrease player's health (removes 1 heart)
        }



    }
    public Map<String, Integer> getIngredientProgress() {
        return ingredientProgress;
    }

}
