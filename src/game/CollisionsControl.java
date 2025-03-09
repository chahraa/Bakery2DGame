package game;
import city.cs.engine.CollisionEvent;
import city.cs.engine.CollisionListener;
import javax.swing.*;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

// This class controls the collisions that the baker makes with all the characters in the game
public class CollisionsControl implements CollisionListener {
    private final Baker baker;
    private Map<String, Integer> ingredients; // all ingredients that should be collected //
    private final Recipe currentRecipe; // the recipe to be made
    private Set<String> collectedIngredients; // what the user is currently collecting
    private final String[] ingredientImages = {
            "data/banana.png",
            "data/egg.png",
            "data/flour_base.png",
            "data/butter.png",
            "data/oats_base.png" // all the images to control the collection
    };

    public CollisionsControl(Baker baker) {
        this.baker = baker;
        this.ingredients = new HashMap<>();
        this.collectedIngredients = new HashSet<>();
        this.currentRecipe = new Recipe();
        for (String image : ingredientImages) {
            ingredients.put(image, 0);
        }

    }
    // collide method to control all baker collisions
    public void collide(CollisionEvent e) {
        // case the baker touches an ingredient , it gets removed from the world and added to the bars as a collected item to keep track of recipe
        if (e.getOtherBody() instanceof Ingredients) {  // Check if Baker collides with an ingredient
            Ingredients ingredient = (Ingredients) e.getOtherBody();
            String imagePath = ingredient.getImagePath();
            collectedIngredients.add(imagePath);
            ingredients.put(imagePath, ingredients.get(imagePath) + 1);
            ingredient.destroy();
            // check if all ingredients collected
            if (currentRecipe.complete(collectedIngredients)) {
                JOptionPane.showMessageDialog(null, "Yay! You just Completed a Recipe, The Banana Bread is ready!");
                collectedIngredients.clear(); // Reset for next recipe
                for (String image : ingredientImages) {
                    ingredients.put(image, 0);
                }
                System.exit(0);
            }
        }
        // case the baker touches mad carrot , he dies
        else if (e.getOtherBody() instanceof Enemy) {
            JOptionPane.showMessageDialog(null, "Game Over! The baker has been defeated by mad carrot !!");
            System.exit(0);

        }
        // case the baker get shot by cheese , he dies
        else if (e.getOtherBody() instanceof Shoot) {
            JOptionPane.showMessageDialog(null, "Game Over! Cheese does not go in a banana bread !!");
            System.exit(0);
        }
        // case the baker touches the knife , he loses one life
        else if (e.getOtherBody().getName() != null && e.getOtherBody().getName().equals("Knife")) {
            System.out.println("Player hit by knife!");
            baker.decreaseHealth(1); // Decrease player's health (removes 1 heart)
        }
    }

    public Map<String, Integer> getIngredientProgress() {
        return ingredients;
    }

}
