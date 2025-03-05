package game;

import city.cs.engine.*;

import org.jbox2d.common.Vec2;

public class Ingredients extends StaticBody {
    private static final float SIZE = 1.5f; // Scale for images

    public Ingredients(World world, String imagePath, float x, float y) {
        super(world);

        // Define a simple shape (small box)
        Shape shape = new BoxShape(1.0f, 1.0f);
        new SolidFixture(this, shape);

        // Add image to represent the ingredient
        addImage(new BodyImage(imagePath, SIZE));

        // Set its fixed position
        setPosition(new Vec2(x, y));
    }
}
