
package game;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
/**
 * The Recipe class manages the required ingredients for completing each level's recipe.
 */
public class Recipe {
    private static final Map<Integer, Set<String>> levelRecipes = new HashMap<>();

    static {
        // Level 1: Banana Bread
        Set<String> level1 = new HashSet<>();
        level1.add("data/banana.png");
        level1.add("data/egg.png");
        level1.add("data/flour.png");
        level1.add("data/butter.png");
        level1.add("data/oats_base.png");
        levelRecipes.put(1, level1);

        // Level 2: Chocolate Cake
        Set<String> level2 = new HashSet<>();
        level2.add("data/choc.png");
        level2.add("data/butter.png");
        level2.add("data/egg.png");
        level2.add("data/sugar.png");
        level2.add("data/vanilla.png");
        level2.add("data/flour.png");
        levelRecipes.put(2, level2);

        // Level 3: Strawberry Pie
        Set<String> level3 = new HashSet<>();
        level3.add("data/flour.png");
        level3.add("data/sugar.png");
        level3.add("data/oil.png");
        level3.add("data/milk.png");
        level3.add("data/egg.png");
        level3.add("data/blue.png");
        levelRecipes.put(3, level3);

        // Level 4: Apple Crumble
        Set<String> level4 = new HashSet<>();
        level4.add("data/vanilla.png");
        level4.add("data/milk.png");
        level4.add("data/sugar.png");
        level4.add("data/flour.png");
        level4.add("data/butter.png");
        level4.add("data/egg.png");
        level4.add("data/egg.png");
        level4.add("data/caramel.png");
        levelRecipes.put(4, level4);
    }

    private final int level;

    /**
     * Constructs a Recipe for a specific level.
     *
     * @param level The level number associated with the recipe.
     */

    public Recipe(int level) {
        this.level = level;
    }

    /**
     * Checks if the collected ingredients complete the recipe.
     *
     * @param collectedIngredients Set of ingredients collected by the player.
     * @return True if all required ingredients are collected, false otherwise.
     */
    public boolean complete(Set<String> collectedIngredients) {
        Set<String> required = levelRecipes.getOrDefault(level, new HashSet<>());
        return collectedIngredients.containsAll(required);
    }
}
