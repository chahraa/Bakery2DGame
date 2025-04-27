
package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;

// This class adds create all ingredients in the world
/**
 * The Ingredients class represents collectible ingredients scattered in the world.
 *
 * Each ingredient has an associated image and a fixed position.
 */
public class Ingredients extends StaticBody {
    private static final float size= 2.5f;
    private final String imagePath; // Scale for images

    /**
     * Constructs a new Ingredient at a specific location with an image in each level.
     *
     * @param world The game world where the ingredient appears.
     * @param imagePath Path to the ingredient image file.
     * @param x The x-coordinate for placement.
     * @param y The y-coordinate for placement.
     */
    public Ingredients(World world, String imagePath, float x, float y) {
        super(world);
        this.imagePath = imagePath;
        Shape shape = new CircleShape(1.0f);
        new SolidFixture(this, shape);
        addImage(new BodyImage(imagePath, size));
        setPosition(new Vec2(x, y));
    }

    /**
     * Gets the image path of this ingredient.
     *
     * @return The image path as a String.
     */
    public String getImagePath() {
        return this.imagePath;
    }

}
