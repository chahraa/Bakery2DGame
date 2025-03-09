package game;
import java.util.HashSet;
import java.util.Set;
// currently , it is only the banana bread recipe
public class Recipe {
    private final Set<String> ingredients ;
    public Recipe() {
        ingredients = new HashSet<>();
        ingredients.add("data/butter.png");
        ingredients.add("data/oats_base.png");
        ingredients.add("data/flour_base.png");
        ingredients.add("data/banana.png");
        ingredients.add("data/egg.png");
    }
    public boolean complete(Set<String> ingredient) {
        return ingredient.containsAll(ingredients);
    }
}
