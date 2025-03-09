package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;

// This class adds create all ingredients in the world
public class Ingredients extends StaticBody {
    private static final float SIZE = 1.5f;
    private final String imagePath; // Scale for images

    // constructor
    public Ingredients(World world, String imagePath, float x, float y) {
        super(world);
        this.imagePath = imagePath;
        Shape shape = new CircleShape(1.0f);
        new SolidFixture(this, shape);
        addImage(new BodyImage(imagePath, SIZE));
        setPosition(new Vec2(x, y));
    }

    public String getImagePath() {
        return this.imagePath;
    }

}
