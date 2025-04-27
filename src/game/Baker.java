package game;
import city.cs.engine.*;
import org.jbox2d.common.Vec2;
import javax.swing.*;
import java.awt.geom.Arc2D;
import java.util.ArrayList;
import java.util.List;

// This is the main character class , the baker , once the game is run the baker is set into the view
/**
 * The Baker class represents the main playable character in the bakery game.
 * The baker can walk, jump, run , collect and track lives using heart icons.
 */
public class Baker extends Walker {
    private static final Shape shape = new PolygonShape(-0.13f,1.9f, 0.9f,0.07f, 0.87f,-1.8f, -0.95f,-1.8f, -0.96f,0.18f, -0.13f,1.9f);
    // polygon editor is used in order to create a complex shape for the baker
    private static final BodyImage image =
            new BodyImage("data/baker2.png", 4.8f);
    // An image is added from the web for him
    private List<StaticBody> hearts; // The lives of the baker are stored in an array list in order to keep track of them
    private int health; // the number of these lives as well

    /**
            * Creates a new Baker with a custom shape, image, health, and position.
     *
             * @param world The world where the baker lives.
            * @param posx The x-coordinate for the baker's start position.
            * @param posy The y-coordinate for the baker's start position.
            * @param level The current game level.
     */

    // hearts created in the view to keep track of the life of the user
    public Baker(World world, float posx, float posy,int level ) {
        super(world, shape);
        addImage(image);
        health = 3;
        setPosition(new Vec2(posx, posy));
        // List to store heart images
        hearts = new ArrayList<>();
        if(level==1) {
            // Create hearts and add to world
            createHearts(world);
        }

    }



    /**
     * Creates heart icons to represent the baker's lives on the screen which they disappear if knife hits them
     *
     * @param world The physics world where hearts are added.
     */

    private void createHearts(World world) {
        for (int i = 0; i < health; i++) {
            StaticBody heart = new StaticBody(world, new CircleShape(0.5f));
            heart.addImage(new BodyImage("data/heart.png", 1.0f));
            heart.setPosition(new Vec2(-10.5f + i * 2f, 3.5f)); // Positioning hearts on the top-left corner
            hearts.add(heart);
        }
    }

    // once the knife is touched the health of the user decreases by one heart until he dies when there are 0 hearts left (created this by the help of AI)

    /**
     * Decreases the baker's health by a heart each time it is hit .
     * Destroys a heart icon and ends the game if health reaches zero.
     *
     * @param amount The amount of health to decrease.
     */
    public void decreaseHealth(int amount) {
        if (health > 0) {
            health -= amount;
            if (hearts.size() > 0) {
                StaticBody heart = hearts.remove(hearts.size() - 1);
                heart.destroy(); // Destroy the heart body from the world
            }
            // If health reaches 0, the player dies
            if (health <= 0) {
                JOptionPane.showMessageDialog(null, "Game Over! The baker was has no more chances to bake!");
                System.exit(0);
            }
        }
    }

    public List<StaticBody> getHearts() {
        return hearts;
    }

}